package io.jmeta.ui.engine;

import java.io.Writer;
import java.io.StringWriter;
import java.io.IOException;
import java.util.*;
import java.util.function.Consumer;

/**
 * The rendering surface passed to every template.
 * <p>
 * Provides:
 * <ul>
 *   <li>Raw HTML output via {@link #html(String)}</li>
 *   <li>Safe escaped text via {@link #text(String)}</li>
 *   <li>Named slot projection (Angular-style {@code <ng-content select="...">})</li>
 *   <li>Component composition via {@link #render(JMetaTemplate, Object)}</li>
 *   <li>Conditional and loop helpers</li>
 * </ul>
 */
public final class RenderContext {

    private final Writer writer;
    private final Map<String, Runnable> slots;
    private final RenderContext parent;

    public RenderContext(Writer writer) {
        this(writer, Collections.emptyMap(), null);
    }

    public RenderContext(Writer writer, Slots slots) {
        this(writer, slots.toMap(), null);
    }

    private RenderContext(Writer writer, Map<String, Runnable> slots, RenderContext parent) {
        this.writer = writer;
        this.slots = slots;
        this.parent = parent;
    }

    // ----- Output primitives -----

    /**
     * Write raw, unescaped HTML. Use only for trusted content.
     */
    public RenderContext html(String raw) {
        try {
            writer.write(raw);
        } catch (IOException e) {
            throw new RenderException("Failed to write HTML", e);
        }
        return this;
    }

    /**
     * Write HTML-escaped text — safe for user-provided content.
     */
    public RenderContext text(String value) {
        if (value != null) {
            html(HtmlEscaper.escape(value));
        }
        return this;
    }

    /**
     * Escape a value and return it (useful for embedding in attributes).
     */
    public String escape(String value) {
        return value == null ? "" : HtmlEscaper.escape(value);
    }

    // ----- Component composition -----

    /**
     * Render a child component inline with its props.
     * This is the core composition primitive — use like an Angular component tag.
     *
     * @param template The component template to render
     * @param props    Typed props for that template
     */
    public <P> RenderContext render(JMetaTemplate<P> template, P props) {
        template.validate(props);
        template.render(props, this);
        return this;
    }

    /**
     * Render a component with a default (unnamed) slot.
     * Equivalent to Angular's {@code <my-comp>children content</my-comp>}.
     */
    public <P> RenderContext render(JMetaTemplate<P> template, P props, Runnable defaultSlot) {
        return render(template, props, Slots.of("default", defaultSlot));
    }

    /**
     * Render a component with named slots projected into it.
     * Equivalent to Angular's {@code <ng-content select="[slot-name]">}.
     */
    public <P> RenderContext render(JMetaTemplate<P> template, P props, Slots slots) {
        template.validate(props);
        RenderContext child = new RenderContext(this.writer, slots.toMap(), this);
        template.render(props, child);
        return this;
    }

    // ----- Slot projection -----

    /**
     * Project a named slot into this render position.
     * If no slot content was provided, renders the fallback.
     *
     * @param name     Slot name (use "default" for default slot)
     * @param fallback Rendered when no slot content provided
     */
    public RenderContext slot(String name, Runnable fallback) {
        Runnable content = slots.get(name);
        if (content != null) {
            content.run();
        } else if (fallback != null) {
            fallback.run();
        }
        return this;
    }

    /**
     * Project the default slot.
     */
    public RenderContext slot() {
        return slot("default", null);
    }

    /**
     * Project a named slot with no fallback.
     */
    public RenderContext slot(String name) {
        return slot(name, null);
    }

    /**
     * Check if a named slot has been provided.
     */
    public boolean hasSlot(String name) {
        return slots.containsKey(name);
    }

    // ----- Control flow helpers -----

    /**
     * Conditional render block.
     */
    public RenderContext when(boolean condition, Runnable block) {
        if (condition) block.run();
        return this;
    }

    /**
     * Conditional render with else branch.
     */
    public RenderContext when(boolean condition, Runnable ifBlock, Runnable elseBlock) {
        if (condition) ifBlock.run();
        else elseBlock.run();
        return this;
    }

    /**
     * Iterate and render each item.
     */
    public <T> RenderContext each(Iterable<T> items, Consumer<T> block) {
        for (T item : items) block.accept(item);
        return this;
    }

    /**
     * Iterate with index access.
     */
    public <T> RenderContext eachIndexed(Iterable<T> items, java.util.function.BiConsumer<Integer, T> block) {
        int i = 0;
        for (T item : items) block.accept(i++, item);
        return this;
    }

    /**
     * Capture the output of a render block into a String (useful for deferred slots).
     */
    public String capture(Consumer<RenderContext> block) {
        StringWriter sw = new StringWriter();
        RenderContext capture = new RenderContext(sw, this.slots, this);
        block.accept(capture);
        return sw.toString();
    }

    /**
     * Start building an HTML attribute string.
     */
    public AttributeBuilder attrs() {
        return new AttributeBuilder(this);
    }
}
