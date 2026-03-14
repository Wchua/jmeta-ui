package io.jmeta.ui.components.layout;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class Modal implements JMetaTemplate<Modal.Props> {

    public enum Size {SM, MD, LG, XL}

    public record Props(String title, Size size, boolean open) {
        public Props(String title) {
            this(title, Size.MD, true);
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        if (!props.open()) return;

        String sizeCls = switch (props.size()) {
            case SM -> "jm-modal--sm";
            case LG -> "jm-modal--lg";
            case XL -> "jm-modal--xl";
            default -> "";
        };

        ctx.html("<div class=\"jm-modal-backdrop\">")
                .html("<div").attrs().cls("jm-modal").cls(sizeCls, !sizeCls.isEmpty()).end().html(">")
                .html("<div class=\"jm-modal__header\">")
                .html("<span class=\"jm-modal__title\">").text(props.title()).html("</span>")
                .html("<button class=\"jm-modal__close\" aria-label=\"Close\">✕</button>")
                .html("</div>")
                .html("<div class=\"jm-modal__body\">").slot("body").html("</div>");

        if (ctx.hasSlot("footer")) {
            ctx.html("<div class=\"jm-modal__footer\">").slot("footer").html("</div>");
        }

        ctx.html("</div></div>");
    }
}
