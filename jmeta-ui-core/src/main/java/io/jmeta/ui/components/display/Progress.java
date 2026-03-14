package io.jmeta.ui.components.display;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class Progress implements JMetaTemplate<Progress.Props> {

    public enum Variant {DEFAULT, SUCCESS, WARNING, DANGER}

    public record Props(
            int value,
            int max,
            String label,
            Variant variant,
            boolean showValue,
            boolean striped,
            boolean large
    ) {
        public Props(int value) {
            this(value,
                    100,
                    null,
                    Variant.DEFAULT,
                    false,
                    false,
                    false);
        }

    }

    @Override
    public void render(Props props, RenderContext ctx) {
        int pct = (int) Math.min(100, Math.max(0, (props.value() * 100.0) / props.max()));

        ctx.html("<div")
                .attrs()
                .cls("jm-progress")
                .cls("jm-progress--lg", props.large())
                .end()
                .html(">");

        if (props.label() != null || props.showValue()) {
            ctx.html("<div class=\"jm-progress__label\">");
            if (props.label() != null) ctx.html("<span>").text(props.label()).html("</span>");
            if (props.showValue()) ctx.html("<span>").text(pct + "%").html("</span>");
            ctx.html("</div>");
        }

        ctx.html("<div class=\"jm-progress__track\">")
                .html("<div")
                .attrs()
                .cls("jm-progress__bar")
                .cls("jm-progress__bar--" + props.variant().name().toLowerCase(),
                        props.variant() != Variant.DEFAULT)
                .cls("jm-progress__bar--striped", props.striped())
                .attr("style", "width:" + pct + "%")
                .end()
                .html("></div>")
                .html("</div>")
                .html("</div>");
    }


    public static PropsBuilder propsBuilder() {
        return new PropsBuilder();
    }

    public static final class PropsBuilder {
        int value, max = 100;
        String label;
        Variant variant = Variant.DEFAULT;
        boolean showValue, striped, large;

        public PropsBuilder value(int v) {
            value = v;
            return this;
        }

        public PropsBuilder max(int v) {
            max = v;
            return this;
        }

        public PropsBuilder label(String v) {
            label = v;
            return this;
        }

        public PropsBuilder variant(Variant v) {
            variant = v;
            return this;
        }

        public PropsBuilder showValue() {
            showValue = true;
            return this;
        }

        public PropsBuilder striped() {
            striped = true;
            return this;
        }

        public PropsBuilder large() {
            large = true;
            return this;
        }

        public Props build() {
            return new Props(value, max, label, variant, showValue, striped, large);
        }
    }

}
