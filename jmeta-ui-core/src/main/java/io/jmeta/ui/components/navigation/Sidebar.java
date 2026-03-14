package io.jmeta.ui.components.navigation;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

public class Sidebar implements JMetaTemplate<Sidebar.Props> {

    public record Item(String label, String icon, String href, boolean active, String badgeLabel) {
        public Item(String label, String icon, String href) {
            this(label, icon, href, false, null);
        }

        public Item(String label, String icon, String href, boolean active) {
            this(label, icon, href, active, null);
        }
    }

    public record Group(String label, List<Item> items) {
    }

    public record Props(List<Group> groups) {
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<aside class=\"jm-sidebar\">");

        for (var group : props.groups()) {
            ctx.html("<div class=\"jm-sidebar__group\">");
            if (group.label() != null) {
                ctx.html("<div class=\"jm-sidebar__group-label\">").text(group.label()).html("</div>");
            }
            for (var item : group.items()) {
                ctx.html("<a")
                        .attrs()
                        .cls("jm-sidebar__item")
                        .cls("jm-sidebar__item--active", item.active())
                        .attr("href", item.href())
                        .end()
                        .html(">");

                ctx.html("<span class=\"jm-sidebar__item-icon\">").html(item.icon()).html("</span>");
                ctx.text(item.label());

                if (item.badgeLabel() != null) {
                    ctx.html("<span class=\"jm-sidebar__item-badge jm-badge jm-badge--primary\">")
                            .text(item.badgeLabel())
                            .html("</span>");
                }

                ctx.html("</a>");
            }
            ctx.html("</div>");
        }

        ctx.html("</aside>");
    }
}
