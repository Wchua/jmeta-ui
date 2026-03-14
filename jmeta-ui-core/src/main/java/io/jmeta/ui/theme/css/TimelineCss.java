package io.jmeta.ui.theme.css;

public final class TimelineCss {
    public static final String CSS = """
            /* ── Timeline ── */
            .jm-timeline { display: flex; flex-direction: column; }
            .jm-timeline__item { display: flex; gap: var(--jm-space-4); position: relative; padding-bottom: var(--jm-space-6); }
            .jm-timeline__item:last-child { padding-bottom: 0; }
            .jm-timeline__indicator { display: flex; flex-direction: column; align-items: center; flex-shrink: 0; }
            .jm-timeline__dot {
              width: 0.75rem; height: 0.75rem; border-radius: 50%;
              background: var(--jm-primary-500); border: 2px solid var(--jm-bg-raised);
              box-shadow: 0 0 0 2px var(--jm-primary-300);
              flex-shrink: 0; margin-top: 0.25rem;
            }
            .jm-timeline__dot--success { background: var(--jm-success-text); box-shadow: 0 0 0 2px var(--jm-success-border); }
            .jm-timeline__dot--danger  { background: var(--jm-danger-text);  box-shadow: 0 0 0 2px var(--jm-danger-border); }
            .jm-timeline__line { flex: 1; width: 1px; background: var(--jm-border); margin-top: var(--jm-space-2); }
            .jm-timeline__item:last-child .jm-timeline__line { display: none; }
            .jm-timeline__content { flex: 1; padding-top: 0.125rem; }
            .jm-timeline__title { font-weight: 600; font-size: 0.9375rem; margin-bottom: 0.25rem; }
            .jm-timeline__meta  { font-size: 0.8rem; color: var(--jm-text-subtle); margin-bottom: 0.4rem; }
            .jm-timeline__desc  { font-size: 0.9rem; color: var(--jm-text-muted); }
            """;
}
