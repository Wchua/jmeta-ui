package io.jmeta.ui.engine;

import java.util.*;

/**
 * Fluent builder for HTML attributes — handles conditional classes,
 * boolean attributes, and safe value escaping.
 * <p>
 * Example:
 * <pre>{@code
 * ctx.html("<button")
 *    .attrs()
 *    .cls("btn")
 *    .cls("btn-primary", isPrimary)
 *    .cls("disabled", isDisabled)
 *    .attr("type", "button")
 *    .attr("data-id", String.valueOf(id))
 *    .boolAttr("disabled", isDisabled)
 *    .end()
 *    .html(">Click me</button>");
 * }</pre>
 */
public final class AttributeBuilder {

    private final RenderContext ctx;
    private final List<String> classes = new ArrayList<>();
    private final LinkedHashMap<String, String> attrs = new LinkedHashMap<>();
    private final List<String> boolAttrs = new ArrayList<>();

    AttributeBuilder(RenderContext ctx) {
        this.ctx = ctx;
    }

    /**
     * Add a CSS class unconditionally.
     */
    public AttributeBuilder cls(String className) {
        if (className != null && !className.isBlank()) classes.add(className);
        return this;
    }

    /**
     * Add a CSS class conditionally.
     */
    public AttributeBuilder cls(String className, boolean condition) {
        if (condition) cls(className);
        return this;
    }

    /**
     * Add a named attribute with an escaped value.
     */
    public AttributeBuilder attr(String name, String value) {
        if (name != null && value != null) attrs.put(name, value);
        return this;
    }

    /**
     * Add a named attribute conditionally.
     */
    public AttributeBuilder attr(String name, String value, boolean condition) {
        if (condition) attr(name, value);
        return this;
    }

    /**
     * Add a boolean attribute (present = true, absent = false).
     */
    public AttributeBuilder boolAttr(String name, boolean present) {
        if (present && name != null) boolAttrs.add(name);
        return this;
    }

    /**
     * Flush all attributes to the RenderContext and return it for chaining.
     */
    public RenderContext end() {
        StringBuilder sb = new StringBuilder();

        if (!classes.isEmpty()) {
            sb.append(" class=\"")
                    .append(HtmlEscaper.escape(String.join(" ", classes)))
                    .append("\"");
        }

        for (var entry : attrs.entrySet()) {
            sb.append(" ")
                    .append(HtmlEscaper.escape(entry.getKey()))
                    .append("=\"")
                    .append(HtmlEscaper.escape(entry.getValue()))
                    .append("\"");
        }

        for (String boolAttr : boolAttrs) {
            sb.append(" ").append(HtmlEscaper.escape(boolAttr));
        }

        return ctx.html(sb.toString());
    }
}