package io.jmeta.ui.engine;

import java.util.*;

/**
 * A named collection of slot content for component projection.
 * <p>
 * Models Angular's {@code <ng-content select="...">} mechanism.
 * <p>
 * Example:
 * <pre>{@code
 * ctx.render(cardTemplate, props, SlotMap.builder()
 *     .slot("header", () -> ctx.html("<h1>Title</h1>"))
 *     .slot("footer", () -> ctx.html("<footer>...</footer>"))
 *     .build()
 * );
 * }</pre>
 */
public final class Slots {

    private final Map<String, Runnable> slots;

    private Slots(Map<String, Runnable> slots) {
        this.slots = Collections.unmodifiableMap(slots);
    }

    /**
     * Create a SlotMap with a single named slot.
     */
    public static Slots of(String name, Runnable content) {
        return builder().slot(name, content).build();
    }

    /**
     * Create a SlotMap with just a default slot.
     */
    public static Slots ofDefault(Runnable content) {
        return of("default", content);
    }

    public Map<String, Runnable> toMap() {
        return Collections.unmodifiableMap(slots);
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private final Map<String, Runnable> slots = new LinkedHashMap<>();

        /**
         * Register content for a named slot.
         */
        public Builder slot(String name, Runnable content) {
            Objects.requireNonNull(name, "Slot name must not be null");
            Objects.requireNonNull(content, "Slot content must not be null");
            slots.put(name, content);
            return this;
        }

        /**
         * Register content for the default slot.
         */
        public Builder defaultSlot(Runnable content) {
            return slot("default", content);
        }

        public Slots build() {
            return new Slots(new LinkedHashMap<>(slots));
        }
    }
}
