package io.jmeta.ui.components.form;


import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

/**
 * JMeta UI Input field component.
 * Renders a full form field: label, input, hint/error messages, prefix/suffix icons.
 */
public final class Input implements JMetaTemplate<Input.Props> {

    public record Props(
            String id,
            String label,
            String type,
            String name,
            String value,
            String placeholder,
            String hint,
            String error,
            String prefixIcon,   // raw HTML icon before input
            String suffixIcon,
            boolean required,
            boolean disabled,
            boolean readonly
    ) {
        public Props {
            if (type == null) type = "text";
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        boolean hasError = props.error() != null && !props.error().isBlank();

        ctx.html("<div class=\"jm-field\">");

        // Label
        if (props.label() != null) {
            ctx.html("<label")
                    .attrs()
                    .cls("jm-label")
                    .cls("jm-label--required", props.required())
                    .attr("for", props.id(), props.id() != null)
                    .end()
                    .html(">")
                    .text(props.label())
                    .html("</label>");
        }

        // Input wrapper
        ctx.html("<div class=\"jm-input-wrap\">");

        if (props.prefixIcon() != null) {
            ctx.html("<span class=\"jm-input-icon\">").html(props.prefixIcon()).html("</span>");
        }

        ctx.html("<input")
                .attrs()
                .cls("jm-input")
                .cls("jm-input--error", hasError)
                .cls("jm-input--icon-left", props.prefixIcon() != null)
                .cls("jm-input--icon-right", props.suffixIcon() != null)
                .attr("type", props.type())
                .attr("id", props.id(), props.id() != null)
                .attr("name", props.name(), props.name() != null)
                .attr("value", props.value(), props.value() != null)
                .attr("placeholder", props.placeholder(), props.placeholder() != null)
                .boolAttr("required", props.required())
                .boolAttr("disabled", props.disabled())
                .boolAttr("readonly", props.readonly())
                .end()
                .html(">");

        if (props.suffixIcon() != null) {
            ctx.html("<span class=\"jm-input-icon jm-input-icon--right\">")
                    .html(props.suffixIcon())
                    .html("</span>");
        }

        ctx.html("</div>"); // input-wrap

        // Hint or error
        if (hasError) {
            ctx.html("<span class=\"jm-error\">⚠ ").text(props.error()).html("</span>");
        } else if (props.hint() != null) {
            ctx.html("<span class=\"jm-hint\">").text(props.hint()).html("</span>");
        }

        ctx.html("</div>"); // field
    }

    public static Props text(String id, String label) {
        return propsBuilder().id(id).label(label).build();
    }

    public static PropsBuilder propsBuilder() {
        return new PropsBuilder();
    }

    public static final class PropsBuilder {
        String id, label, type = "text", name, value, placeholder, hint, error, prefixIcon, suffixIcon;
        boolean required, disabled, readonly;

        public PropsBuilder id(String v) {
            id = v;
            return this;
        }

        public PropsBuilder label(String v) {
            label = v;
            return this;
        }

        public PropsBuilder type(String v) {
            type = v;
            return this;
        }

        public PropsBuilder name(String v) {
            name = v;
            return this;
        }

        public PropsBuilder value(String v) {
            value = v;
            return this;
        }

        public PropsBuilder placeholder(String v) {
            placeholder = v;
            return this;
        }

        public PropsBuilder hint(String v) {
            hint = v;
            return this;
        }

        public PropsBuilder error(String v) {
            error = v;
            return this;
        }

        public PropsBuilder prefixIcon(String v) {
            prefixIcon = v;
            return this;
        }

        public PropsBuilder suffixIcon(String v) {
            suffixIcon = v;
            return this;
        }

        public PropsBuilder required() {
            required = true;
            return this;
        }

        public PropsBuilder disabled() {
            disabled = true;
            return this;
        }

        public PropsBuilder readonly() {
            readonly = true;
            return this;
        }

        public Props build() {
            return new Props(id, label, type, name, value, placeholder, hint, error,
                    prefixIcon, suffixIcon, required, disabled, readonly);
        }
    }
}