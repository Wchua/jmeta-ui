package io.jmeta.ui.components.layout;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class Alert implements JMetaTemplate<Alert.Props> {

    public enum Variant {SUCCESS, WARNING, DANGER, INFO}

    public record Props(String title, String message, Variant variant, boolean dismissible) {
        public Props(String message, Variant variant) {
            this(null, message, variant, false);
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        String icon = switch (props.variant()) {
            case SUCCESS -> "✓";
            case WARNING -> "⚠";
            case DANGER -> "✕";
            case INFO -> "ℹ";
        };

        ctx.html("<div")
                .attrs()
                .cls("jm-alert")
                .cls("jm-alert--" + props.variant().name().toLowerCase())
                .cls("jm-alert--dismissible", props.dismissible())
                .end()
                .html(">");

        ctx.html("<span class=\"jm-alert__icon\">").html(icon).html("</span>");
        ctx.html("<div class=\"jm-alert__body\">");

        if (props.title() != null) {
            ctx.html("<div class=\"jm-alert__title\">").text(props.title()).html("</div>");
        }

        ctx.html("<div>").text(props.message()).html("</div>");
        ctx.html("</div>");

        if (props.dismissible()) {
            ctx.html("<button class=\"jm-alert__close\" aria-label=\"Close\">✕</button>");
        }

        ctx.html("</div>");
    }


    public static Props success(String msg) {
        return new Props(msg, Variant.SUCCESS);
    }

    public static Props warning(String msg) {
        return new Props(msg, Variant.WARNING);
    }

    public static Props danger(String msg) {
        return new Props(msg, Variant.DANGER);
    }

    public static Props info(String msg) {
        return new Props(msg, Variant.INFO);
    }

}
