package io.jmeta.ui.theme.css;

public final class StatCardCss {
    public static final String CSS = """
            /* ── Stat Card ── */
            .jm-stat {
              padding: var(--jm-space-5) var(--jm-space-6);
              background: var(--jm-bg-raised); border: 1px solid var(--jm-border);
              border-radius: var(--jm-radius-md); box-shadow: var(--jm-shadow-sm);
            }
            .jm-stat__label { font-size: 0.8125rem; font-weight: 500; color: var(--jm-text-muted); margin-bottom: var(--jm-space-2); }
            .jm-stat__value { font-size: 2rem; font-weight: 700; color: var(--jm-text); line-height: 1; margin-bottom: var(--jm-space-2); font-family: var(--jm-font-display); }
            .jm-stat__delta { font-size: 0.8125rem; font-weight: 500; display: flex; align-items: center; gap: 0.3rem; }
            .jm-stat__delta--up   { color: var(--jm-success-text); }
            .jm-stat__delta--down { color: var(--jm-danger-text); }
            """;
}
