# JMeta UI

A **typesafe, component-composable** Java template renderer.
Inspired by **JTE's compile-time safety** and **Angular's slot/projection model**.

---

## Core Concepts

| Concept | JMeta                         | Angular Equivalent |
|---|-------------------------------|---|
| Component | `JMetaTemplate<P>`            | `@Component` |
| Props | `record Props(...)`           | `@Input()` properties |
| Slot projection | `Slots` + `ctx.slot("name")`  | `<ng-content select="...">` |
| Composition | `ctx.render(template, props)` | Component tag in template |
| Escape | `ctx.text(value)`             | `{{ value }}` |
| Raw HTML | `ctx.html(raw)`               | `[innerHTML]` |

---

## Quick Start

### 1. Define a Component

```java
public final class AlertTemplate implements JMetaTemplate<AlertTemplate.Props> {

    public record Props(String message, String type) {
        public Props { if (message == null) throw new IllegalArgumentException(); }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<div")
           .attrs()
               .cls("alert")
               .cls("alert--" + props.type())
           .end()
           .html(">")
           .text(props.message())   // ← safe, escaped
           .html("</div>");
    }
}
```

### 2. Render It

```java
TemplateEngine engine = TemplateEngine.create();

String html = engine.render(
    new AlertTemplate(),
    new AlertTemplate.Props("Watch out!", "warning")
);
// → <div class="alert alert--warning">Watch out!</div>
```

---

## Named Slots (Angular ng-content)

### Define a Layout Component

```java
public final class CardTemplate implements JMetaTemplate<CardTemplate.Props> {

    public record Props(boolean bordered) {}

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<div class=\"card\">");

        // Named slot with optional fallback
        ctx.html("<div class=\"card__header\">");
        ctx.slot("header", () -> ctx.html("<span>Untitled</span>"));
        ctx.html("</div>");

        ctx.html("<div class=\"card__body\">");
        ctx.slot("body");   // no fallback — empty if not provided
        ctx.html("</div>");

        ctx.html("</div>");
    }
}
```

### Project Content Into It

```java
String html = engine.render(
    new CardTemplate(),
    new CardTemplate.Props(true),
    Slots.builder()
        .slot("header", () -> ctx.html("<h2>My Card</h2>"))
        .slot("body",   () -> ctx.html("<p>Some content</p>"))
        .build()
);
```

---

## Deep Composition

Templates compose by holding references to child templates:

```java
public final class PageTemplate implements JMetaTemplate<PageTemplate.Props> {

    // Stateless components — safe as fields
    private final NavTemplate  nav  = new NavTemplate();
    private final CardTemplate card = new CardTemplate();
    private final ButtonTemplate btn = new ButtonTemplate();

    public record Props(String title, List<String> items) {}

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.render(nav, new NavTemplate.Props(props.title()));

        ctx.render(card, new CardTemplate.Props(true),
            Slots.builder()
                .slot("header", () -> ctx.html("<h1>").text(props.title()).html("</h1>"))
                .slot("body", () -> {
                    ctx.html("<ul>");
                    ctx.each(props.items(), item ->
                        ctx.html("<li>").text(item).html("</li>")
                    );
                    ctx.html("</ul>");
                })
                .slot("footer", () ->
                    ctx.render(btn, ButtonTemplate.Props.primary("Done"))
                )
                .build()
        );
    }
}
```

---

## RenderContext API

```java
// Output
ctx.html("<div>")          // raw HTML — trusted only
ctx.text(userInput)        // HTML-escaped — always use for user data
ctx.escape(value)          // returns escaped String

// Component composition
ctx.render(template, props)
ctx.render(template, props, slots)
ctx.render(template, props, defaultSlotRunnable)

// Slots
ctx.slot("name")                       // project named slot
ctx.slot("name", () -> fallback)       // with fallback
ctx.slot()                             // default slot
ctx.hasSlot("name")                    // check if slot provided

// Control flow
ctx.when(condition, () -> ...)
ctx.when(condition, () -> ..., () -> elseBlock)
ctx.each(items, item -> ...)
ctx.eachIndexed(items, (i, item) -> ...)

// Attributes (fluent)
ctx.attrs()
   .cls("btn")
   .cls("btn-primary", isPrimary)
   .attr("type", "button")
   .attr("data-id", id, id != null)
   .boolAttr("disabled", isDisabled)
   .end()

// Capture
String fragment = ctx.capture(c -> c.render(badge, props));
```

---

## Validation

Override `validate(P props)` for compile-safe prop constraints:

```java
@Override
public void validate(Props props) {
    if (props.maxItems() < 0)
        throw new RenderException("maxItems must be >= 0");
}
```

---

## TemplateEngine API

```java
TemplateEngine engine = TemplateEngine.create();

// → String
engine.render(template, props)
engine.render(template, props, slots)

// → Writer
engine.renderTo(template, props, writer)
engine.renderTo(template, props, slots, writer)

// → OutputStream (UTF-8)
engine.renderTo(template, props, outputStream)
```

---

## Type Safety Guarantees

- Props are **Java records** — immutable, validated at construction
- `JMetaTemplate<P>` is **generic** — the compiler rejects wrong prop types
- `ctx.render(template, wrongProps)` **won't compile**
- No reflection, no annotation processors, no code generation

---

## Integration with http handlers

```java
// In your HTTP handler:
public void handle(Request req, Response res) throws IOException {
    var props = new PageTemplate.Props(
        "Dashboard",
        req.user().email(),
        invoiceService.findAll()
    );
    engine.renderTo(new PageTemplate(), props, res.outputStream());
}
```