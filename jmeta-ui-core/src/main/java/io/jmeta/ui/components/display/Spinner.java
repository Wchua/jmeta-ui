package io.jmeta.ui.components.display;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class Spinner implements JMetaTemplate<Spinner.Props> {
    public enum Size {XS, SM, MD, LG}

    public record Props(Size size, boolean white) {
        public Props() {
            this(Size.MD, false);
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        String sizeCls = switch (props.size()) {
            case XS -> "jm-spinner--xs";
            case SM -> "jm-spinner--sm";
            case LG -> "jm-spinner--lg";
            default -> "jm-spinner--md";
        };
        ctx.html("<span")
                .attrs()
                .cls("jm-spinner")
                .cls(sizeCls)
                .cls("jm-spinner--white", props.white())
                .attr("role", "status")
                .attr("aria-label", "Loading")
                .end()
                .html("></span>");
    }
}
