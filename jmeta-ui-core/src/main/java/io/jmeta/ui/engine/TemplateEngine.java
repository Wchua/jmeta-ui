package io.jmeta.ui.engine;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * The main rendering engine for JMeta templates.
 * <p>
 * Renders any {@link JMetaTemplate} to a {@link String}, {@link Writer},
 * or {@link OutputStream}.
 * <p>
 * Example:
 * <pre>{@code
 * TemplateEngine engine = TemplateEngine.create();
 *
 * String html = engine.render(new PageTemplate(), new PageTemplate.Props(
 *     "My Page",
 *     List.of(item1, item2)
 * ));
 * }</pre>
 */
public final class TemplateEngine {

    private TemplateEngine() {
    }

    public static TemplateEngine create() {
        return new TemplateEngine();
    }

    public <P> String render(JMetaTemplate<P> template, P props) {
        StringWriter sw = new StringWriter();
        render(template, props, sw);
        return sw.toString();
    }

    public <P> String render(JMetaTemplate<P> template, P props, Slots slots) {
        StringWriter sw = new StringWriter();
        render(template, props, slots, sw);
        return sw.toString();
    }

    public <P> void render(JMetaTemplate<P> template, P props, Writer writer) {
        RenderContext ctx = new RenderContext(writer);
        template.validate(props);
        template.render(props, ctx);
    }

    public <P> void render(JMetaTemplate<P> template, P props, Slots slots, Writer writer) {
        RenderContext ctx = new RenderContext(writer, slots);
        template.validate(props);
        template.render(props, ctx);
    }

    public <P> void render(JMetaTemplate<P> template, P props, OutputStream out) {
        try (Writer w = new OutputStreamWriter(out, StandardCharsets.UTF_8)) {
            render(template, props, w);
        } catch (IOException e) {
            throw new RenderException("Failed to write to output stream", e);
        }
    }
}