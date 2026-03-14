package io.jmeta.ui.components.form;


import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

/**
 * JMeta UI Button component.
 *
 * <pre>{@code
 * ctx.render(new Button(), Button.propsBuilder()
 *     .label("Save Changes")
 *     .variant(Button.Variant.PRIMARY)
 *     .size(Button.Size.MD)
 *     .build()
 * );
 * }</pre>
 */
public final class Button implements JMetaTemplate<Button.Props> {

    public enum Variant {PRIMARY, SECONDARY, DANGER, GHOST, OUTLINE}

    public enum Size {SM, MD, LG}

    public enum Type {BUTTON, SUBMIT, RESET}

    public record Props(
            String label,
            Variant variant,
            Size size,
            boolean disabled,
            boolean loading,
            boolean iconOnly,
            String iconHtml,   // raw SVG/emoji/icon HTML shown before label
            Type type,
            String id,
            String extraCss
    ) {
        public Props {
            if (variant == null) variant = Variant.PRIMARY;
            if (size == null) size = Size.MD;
            if (type == null) type = Type.BUTTON;
        }

    }

    @Override
    public void render(Props props, RenderContext ctx) {
        String variantCls = "jm-btn--" + props.variant().name().toLowerCase();
        String sizeCls = switch (props.size()) {
            case SM -> "jm-btn--sm";
            case LG -> "jm-btn--lg";
            default -> "";
        };

        ctx.html("<button")
                .attrs()
                .cls("jm-btn")
                .cls(variantCls)
                .cls(sizeCls, !sizeCls.isEmpty())
                .cls("jm-btn--icon", props.iconOnly())
                .cls("jm-btn--loading", props.loading())
                .cls("jm-btn--disabled", props.disabled())
                .cls(props.extraCss(), props.extraCss() != null && !props.extraCss().isBlank())
                .attr("type", props.type().name().toLowerCase())
                .attr("id", props.id(), props.id() != null)
                .boolAttr("disabled", props.disabled() || props.loading())
                .end()
                .html(">");

        if (props.loading()) {
            ctx.html("<span class=\"jm-btn__spinner\"></span>");
        } else if (props.iconHtml() != null) {
            ctx.html("<span class=\"jm-btn__icon\">").html(props.iconHtml()).html("</span>");
        }

        if (!props.iconOnly() && !props.label().isBlank()) {
            ctx.text(props.label());
        }

        ctx.html("</button>");
    }


    public static Props primary(String label) {
        return propsBuilder().label(label).build();
    }

    public static Props secondary(String label) {
        return propsBuilder().label(label).variant(Variant.SECONDARY).build();
    }

    public static Props danger(String label) {
        return propsBuilder().label(label).variant(Variant.DANGER).build();
    }

    public static Props ghost(String label) {
        return propsBuilder().label(label).variant(Variant.GHOST).build();
    }

    public static Props outline(String label) {
        return propsBuilder().label(label).variant(Variant.OUTLINE).build();
    }

    public static PropsBuilder propsBuilder() {
        return new PropsBuilder();
    }

    public static final class PropsBuilder {
        String label = "";
        Variant variant = Variant.PRIMARY;
        Size size = Size.MD;
        boolean disabled;
        boolean loading;
        boolean iconOnly;
        String iconHtml;
        Type type = Type.BUTTON;
        String id;
        String extraCss;

        public PropsBuilder label(String v) {
            label = v;
            return this;
        }

        public PropsBuilder variant(Variant v) {
            variant = v;
            return this;
        }

        public PropsBuilder size(Size v) {
            size = v;
            return this;
        }

        public PropsBuilder disabled() {
            disabled = true;
            return this;
        }

        public PropsBuilder loading() {
            loading = true;
            return this;
        }

        public PropsBuilder iconOnly() {
            iconOnly = true;
            return this;
        }

        public PropsBuilder icon(String html) {
            iconHtml = html;
            return this;
        }

        public PropsBuilder type(Type type) {
            this.type = type;
            return this;
        }

        public PropsBuilder id(String v) {
            id = v;
            return this;
        }

        public PropsBuilder extraCss(String v) {
            extraCss = v;
            return this;
        }

        public Props build() {
            return new Props(label, variant, size, disabled, loading, iconOnly, iconHtml, type, id, extraCss);
        }
    }
}