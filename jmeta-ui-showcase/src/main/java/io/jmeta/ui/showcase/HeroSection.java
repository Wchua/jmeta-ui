package io.jmeta.ui.showcase;

import io.jmeta.ui.components.display.*;
import io.jmeta.ui.components.form.*;
import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

/**
 * The hero header section rendered entirely via JMetaTemplate components.
 */
public final class HeroSection implements JMetaTemplate<HeroSection.Props> {

    public record Props() {
    }

    private final Button btn = new Button();
    private final Badge badge = new Badge();

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<div class=\"sc-hero\">")
                .html("<div class=\"sc-hero__inner\">");

        // Eyebrow
        ctx.html("<div class=\"sc-hero__eyebrow\">jmeta — UI library</div>");

        // Title
        ctx.html("<h1 class=\"sc-hero__title\">JMeta <em>UI</em></h1>");

        // Description
        ctx.html("<p class=\"sc-hero__desc\">")
                .html("A fully typesafe, composable component library built on ")
                .html("<code style=\"font-family:var(--jm-font-mono);font-size:.9em;background:var(--jm-primary-50);padding:.1em .4em;border-radius:4px;border:1px solid var(--jm-primary-200);color:var(--jm-primary-700)\">")
                .html("JMetaTemplate&lt;P&gt;</code>")
                .html(". Every component is a Java record. Every layout uses named slots. ")
                .html("Zero reflection. Zero code generation.")
                .html("</p>");

        // Feature chips
        ctx.html("<div class=\"sc-hero__chips\">");
        List<String> chips = List.of("Java 21+", "Records", "Named Slots", "Type-safe Props",
                "No Reflection", "No Codegen", "Light & Dark");
        ctx.each(chips, chip ->
                ctx.render(badge, new Badge.Props(chip, Badge.Variant.PRIMARY))
        );
        ctx.html("</div>");

        // CTA buttons
        ctx.html("<div style=\"display:flex;gap:.75rem;flex-wrap:wrap;margin-bottom:2.5rem;\">");
        ctx.render(btn, Button.propsBuilder()
                .label("View on GitHub")
                .variant(Button.Variant.PRIMARY)
                .build()
        );
        ctx.render(btn, Button.propsBuilder()
                .label("Get Started")
                .variant(Button.Variant.OUTLINE)
                .build()
        );
        ctx.html("</div>");

        // Stats
        ctx.html("<div class=\"sc-hero__stats\">");
        record Stat(String value, String label) {
        }
        List<Stat> stats = List.of(
                new Stat("22", "Components"),
                new Stat("0", "Dependencies"),
                new Stat("100%", "Type-safe"),
                new Stat("Java 21+", "Required")
        );
        ctx.each(stats, s ->
                ctx.html("<div>")
                        .html("<div class=\"sc-hero__stat-value\">").text(s.value()).html("</div>")
                        .html("<div class=\"sc-hero__stat-label\">").text(s.label()).html("</div>")
                        .html("</div>")
        );
        ctx.html("</div>");

        ctx.html("</div>") // sc-hero__inner
                .html("</div>"); // sc-hero
    }
}