package io.jmeta.ui.components.display;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class StatCard implements JMetaTemplate<StatCard.Props> {

    public record Props(String label, String value, String delta, boolean deltaUp, String subtext) {
        public Props(String label, String value) {
            this(label, value, null, true, null);
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<div class=\"jm-stat\">")
                .html("<div class=\"jm-stat__label\">").text(props.label()).html("</div>")
                .html("<div class=\"jm-stat__value\">").text(props.value()).html("</div>");

        if (props.delta() != null) {
            String dir = props.deltaUp() ? "up" : "down";
            String arrow = props.deltaUp() ? "↑" : "↓";
            ctx.html("<div class=\"jm-stat__delta jm-stat__delta--" + dir + "\">")
                    .html("<span>" + arrow + "</span>")
                    .text(props.delta())
                    .html("</div>");
        }

        if (props.subtext() != null) {
            ctx.html("<div style=\"font-size:0.8125rem;color:var(--jm-text-subtle);margin-top:0.5rem;\">")
                    .text(props.subtext()).html("</div>");
        }

        ctx.html("</div>");
    }
}
