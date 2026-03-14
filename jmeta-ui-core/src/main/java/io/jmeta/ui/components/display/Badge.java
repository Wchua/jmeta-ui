package io.jmeta.ui.components.display;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class Badge implements JMetaTemplate<Badge.Props> {

    public enum Variant {PRIMARY, SUCCESS, WARNING, DANGER, INFO, NEUTRAL}

    public record Props(String label, Variant variant, boolean dot) {
        public Props(String label, Variant variant) {
            this(label, variant, false);
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<span")
                .attrs()
                .cls("jm-badge")
                .cls("jm-badge--" + props.variant().name().toLowerCase())
                .cls("jm-badge--dot", props.dot())
                .end()
                .html(">")
                .text(props.label())
                .html("</span>");
    }


    public static Props success(String l) {
        return new Props(l, Variant.SUCCESS);
    }

    public static Props warning(String l) {
        return new Props(l, Variant.WARNING);
    }

    public static Props danger(String l) {
        return new Props(l, Variant.DANGER);
    }

    public static Props info(String l) {
        return new Props(l, Variant.INFO);
    }

    public static Props neutral(String l) {
        return new Props(l, Variant.NEUTRAL);
    }

}
