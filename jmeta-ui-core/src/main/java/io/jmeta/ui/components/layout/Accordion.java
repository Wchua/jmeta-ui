package io.jmeta.ui.components.layout;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

public class Accordion implements JMetaTemplate<Accordion.Props> {

    public record Item(String title, String body, boolean open) {
        public Item(String title, String body) {
            this(title, body, false);
        }
    }

    public record Props(List<Item> items) {
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<div class=\"jm-accordion\">");
        for (var item : props.items()) {
            ctx.html("<div")
                    .attrs()
                    .cls("jm-accordion__item")
                    .cls("jm-accordion__item--open", item.open())
                    .end()
                    .html(">")
                    .html("<button class=\"jm-accordion__trigger\">")
                    .text(item.title())
                    .html("<span class=\"jm-accordion__icon\">▾</span>")
                    .html("</button>")
                    .html("<div class=\"jm-accordion__body\">")
                    .text(item.body())
                    .html("</div></div>");
        }
        ctx.html("</div>");
    }
}
