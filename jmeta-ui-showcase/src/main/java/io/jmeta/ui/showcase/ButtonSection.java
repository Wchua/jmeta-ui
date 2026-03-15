package io.jmeta.ui.showcase;

import io.jmeta.ui.components.form.*;
import io.jmeta.ui.components.layout.*;
import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;
import io.jmeta.ui.engine.Slots;

import java.util.List;

public final class ButtonSection implements JMetaTemplate<ButtonSection.Props> {

    public record Props() {
    }

    private final Button btn = new Button();
    private final Card card = new Card();

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<section class=\"sc-section\" id=\"buttons\">");

        // Section header
        ctx.html("<div class=\"sc-section__header\">")
                .html("<h2 class=\"sc-section__title\">Button</h2>")
                .html("<p class=\"sc-section__desc\">")
                .html("Five variants, three sizes, loading and disabled states, icon prefix support. ")
                .html("Factory shortcuts: <code>Button.primary(\"Save\")</code>")
                .html("</p>")
                .html("</div>");

        ctx.html("<div class=\"sc-grid sc-grid--2\">");

        // Variants card
        ctx.render(card, Card.propsBuilder().title("Variants").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div class=\"sc-demo__body\">");
                    for (var v : Button.Variant.values()) {
                        ctx.render(btn, Button.propsBuilder()
                                .label(capitalize(v.name()))
                                .variant(v)
                                .build()
                        );
                    }
                    ctx.html("</div>");
                }).build()
        );

        // Sizes card
        ctx.render(card, Card.propsBuilder().title("Sizes").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div class=\"sc-demo__body sc-demo__body--vcenter\">");
                    ctx.render(btn, Button.propsBuilder().label("Small").size(Button.Size.SM).build());
                    ctx.render(btn, Button.propsBuilder().label("Medium").build());
                    ctx.render(btn, Button.propsBuilder().label("Large").size(Button.Size.LG).build());
                    ctx.html("</div>");
                }).build()
        );

        // States card
        ctx.render(card, Card.propsBuilder().title("States").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div class=\"sc-demo__body\">");
                    ctx.render(btn, Button.propsBuilder().label("Disabled").disabled().build());
                    ctx.render(btn, Button.propsBuilder().label("Loading").loading().build());
                    ctx.render(btn, Button.propsBuilder().label("With Icon").icon("📤").build());
                    ctx.render(btn, Button.propsBuilder()
                            .label("Danger").variant(Button.Variant.DANGER)
                            .icon("🗑").build()
                    );
                    ctx.html("</div>");
                }).build()
        );

        // Usage snippet
        ctx.render(card, Card.propsBuilder().title("Usage").build(),
                Slots.builder().slot("body", () ->
                        ctx.html("<pre class=\"sc-code\">")
                                .html("<span class=\"cmt\">// Static factory shortcut</span>\n")
                                .html("<span class=\"cls\">Button</span>")
                                .html(".<span class=\"met\">primary</span>(<span class=\"str\">\"Save Changes\"</span>)\n\n")
                                .html("<span class=\"cmt\">// Builder API</span>\n")
                                .html("<span class=\"cls\">Button</span>.<span class=\"met\">propsBuilder</span>()\n")
                                .html("    .<span class=\"met\">label</span>(<span class=\"str\">\"Submit\"</span>)\n")
                                .html("    .<span class=\"met\">variant</span>(<span class=\"cls\">Variant</span>.PRIMARY)\n")
                                .html("    .<span class=\"met\">size</span>(<span class=\"cls\">Size</span>.LG)\n")
                                .html("    .<span class=\"met\">build</span>()\n")
                                .html("</pre>")
                ).build()
        );

        ctx.html("</div></section>");
    }

    private static String capitalize(String s) {
        return s.charAt(0) + s.substring(1).toLowerCase();
    }
}