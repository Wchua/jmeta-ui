package io.jmeta.ui.components.form;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

public final class Select implements JMetaTemplate<Select.Props> {

    public record Option(String value, String label, boolean disabled) {
        public Option(String value, String label) {
            this(value, label, false);
        }
    }

    public record OptionGroup(String label, List<Option> options) {
    }

    public record Props(
            String id,
            String label,
            String name,
            String value,
            List<Option> options,
            List<OptionGroup> groups,
            String placeholder,
            String hint,
            String error,
            boolean required,
            boolean disabled
    ) {
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        boolean hasError = props.error() != null && !props.error().isBlank();

        ctx.html("<div class=\"jm-field\">");

        if (props.label() != null) {
            ctx.html("<label")
                    .attrs()
                    .cls("jm-label")
                    .cls("jm-label--required", props.required())
                    .attr("for", props.id(), props.id() != null)
                    .end()
                    .html(">").text(props.label()).html("</label>");
        }

        ctx.html("<select")
                .attrs()
                .cls("jm-select")
                .cls("jm-input--error", hasError)
                .attr("id", props.id(), props.id() != null)
                .attr("name", props.name(), props.name() != null)
                .boolAttr("required", props.required())
                .boolAttr("disabled", props.disabled())
                .end()
                .html(">");

        if (props.placeholder() != null) {
            ctx.html("<option value=\"\" disabled")
                    .when(props.value() == null || props.value().isBlank(), () -> ctx.html(" selected"))
                    .html(">").text(props.placeholder()).html("</option>");
        }

        // Flat options
        for (var opt : props.options()) {
            ctx.html("<option")
                    .attrs()
                    .attr("value", opt.value())
                    .boolAttr("disabled", opt.disabled())
                    .boolAttr("selected", opt.value().equals(props.value()))
                    .end()
                    .html(">").text(opt.label()).html("</option>");
        }

        // Option groups
        for (var group : props.groups()) {
            ctx.html("<optgroup").attrs().attr("label", group.label()).end().html(">");
            for (var opt : group.options()) {
                ctx.html("<option")
                        .attrs()
                        .attr("value", opt.value())
                        .boolAttr("disabled", opt.disabled())
                        .boolAttr("selected", opt.value().equals(props.value()))
                        .end()
                        .html(">").text(opt.label()).html("</option>");
            }
            ctx.html("</optgroup>");
        }

        ctx.html("</select>");

        if (hasError) {
            ctx.html("<span class=\"jm-error\">⚠ ").text(props.error()).html("</span>");
        } else if (props.hint() != null) {
            ctx.html("<span class=\"jm-hint\">").text(props.hint()).html("</span>");
        }

        ctx.html("</div>");
    }

    public static PropsBuilder propsBuilder() {
        return new PropsBuilder();
    }

    public static final class PropsBuilder {
        String id, label, name, value, placeholder, hint, error;
        List<Option> options = List.of();
        List<OptionGroup> groups = List.of();
        boolean required, disabled;

        public PropsBuilder id(String v) {
            id = v;
            return this;
        }

        public PropsBuilder label(String v) {
            label = v;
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

        public PropsBuilder options(List<Option> v) {
            options = v;
            return this;
        }

        public PropsBuilder groups(List<OptionGroup> v) {
            groups = v;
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

        public PropsBuilder required() {
            required = true;
            return this;
        }

        public PropsBuilder disabled() {
            disabled = true;
            return this;
        }

        public Props build() {
            return new Props(id, label, name, value, options, groups,
                    placeholder, hint, error, required, disabled);
        }
    }

}