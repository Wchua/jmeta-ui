package io.jmeta.ui.components.navigation;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

public class Breadcrumb implements JMetaTemplate<Breadcrumb.Props> {

    public record Item(String label, String href) {
        public Item(String label) {
            this(label, null);
        }  // last item (no link)
    }

    public record Props(List<Item> items, String separator) {
        public Props(List<Item> items) {
            this(items, "/");
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<nav aria-label=\"Breadcrumb\">")
                .html("<ol class=\"jm-breadcrumb\">");

        List<Item> items = props.items();
        for (int i = 0; i < items.size(); i++) {
            var item = items.get(i);
            boolean isLast = i == items.size() - 1;

            ctx.html("<li")
                    .attrs()
                    .cls("jm-breadcrumb__item")
                    .cls("jm-breadcrumb__item--active", isLast)
                    .attr("aria-current", "page", isLast)
                    .end()
                    .html(">");

            if (i > 0) {
                ctx.html("<span class=\"jm-breadcrumb__sep\" aria-hidden=\"true\">")
                        .text(props.separator())
                        .html("</span>");
            }

            if (!isLast && item.href() != null) {
                ctx.html("<a").attrs().attr("href", item.href()).end().html(">")
                        .text(item.label())
                        .html("</a>");
            } else {
                ctx.text(item.label());
            }

            ctx.html("</li>");
        }

        ctx.html("</ol></nav>");
    }
}
