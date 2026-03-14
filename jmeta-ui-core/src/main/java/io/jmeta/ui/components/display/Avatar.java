package io.jmeta.ui.components.display;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class Avatar implements JMetaTemplate<Avatar.Props> {

    public enum Size {XS, SM, MD, LG, XL}

    public record Props(String src, String initials, String alt, Size size, boolean square) {
        public Props(String initials) {
            this(null, initials, null, Size.MD, false);
        }

        public Props(String src, String alt) {
            this(src, null, alt, Size.MD, false);
        }

    }

    @Override
    public void render(Props props, RenderContext ctx) {
        String sizeCls = switch (props.size()) {
            case XS -> "jm-avatar--xs";
            case SM -> "jm-avatar--sm";
            case LG -> "jm-avatar--lg";
            case XL -> "jm-avatar--xl";
            default -> "jm-avatar--md";
        };

        ctx.html("<div")
                .attrs()
                .cls("jm-avatar")
                .cls(sizeCls)
                .cls("jm-avatar--square", props.square())
                .end()
                .html(">");

        if (props.src() != null) {
            ctx.html("<img")
                    .attrs()
                    .attr("src", props.src())
                    .attr("alt", props.alt() != null ? props.alt() : "")
                    .end()
                    .html(">");
        } else if (props.initials() != null) {
            ctx.text(props.initials());
        }

        ctx.html("</div>");
    }


    public static PropsBuilder propsBuilder() {
        return new PropsBuilder();
    }

    public static final class PropsBuilder {
        String src, initials, alt;
        Size size = Size.MD;
        boolean square;

        public PropsBuilder src(String v) {
            src = v;
            return this;
        }

        public PropsBuilder initials(String v) {
            initials = v;
            return this;
        }

        public PropsBuilder alt(String v) {
            alt = v;
            return this;
        }

        public PropsBuilder size(Size v) {
            size = v;
            return this;
        }

        public PropsBuilder square() {
            square = true;
            return this;
        }

        public Props build() {
            return new Props(src, initials, alt, size, square);
        }
    }
}
