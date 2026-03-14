package io.jmeta.ui.components.layout;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

public class Tabs implements JMetaTemplate<Tabs.Props> {

    public enum Style {LINE, PILLS}

    public record Tab(String id, String label, boolean active) {
        public Tab(String id, String label) {
            this(id, label, false);
        }
    }

    public record Props(List<Tab> tabs, Style style) {
        public Props(List<Tab> tabs) {
            this(tabs, Style.LINE);
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<div")
                .attrs()
                .cls("jm-tabs")
                .cls("jm-tabs--pills", props.style() == Style.PILLS)
                .end()
                .html(">");

        ctx.html("<div class=\"jm-tabs__list\" role=\"tablist\">");
        for (var tab : props.tabs()) {
            ctx.html("<button")
                    .attrs()
                    .cls("jm-tabs__tab")
                    .cls("jm-tabs__tab--active", tab.active())
                    .attr("role", "tab")
                    .attr("id", "tab-" + tab.id())
                    .attr("aria-controls", "panel-" + tab.id())
                    .attr("aria-selected", tab.active() ? "true" : "false")
                    .end()
                    .html(">")
                    .text(tab.label())
                    .html("</button>");
        }
        ctx.html("</div>");

        ctx.slot("panels", () ->
                ctx.html("<div class=\"jm-tabs__panel\"></div>")
        );

        ctx.html("</div>");
    }
}
