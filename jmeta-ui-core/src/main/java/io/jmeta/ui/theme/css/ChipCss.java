package io.jmeta.ui.theme.css;

public final class ChipCss {
    public static final String CSS = """
            /* ── Chip / Pill ── */
            .jm-chip {
              display: inline-flex; align-items: center; gap: var(--jm-space-2);
              padding: 0.375rem var(--jm-space-3);
              background: var(--jm-bg-sunken); border: 1.5px solid var(--jm-border-strong);
              border-radius: var(--jm-radius-full); font-size: 0.875rem; cursor: pointer;
              transition: all var(--jm-duration) var(--jm-ease);
            }
            .jm-chip:hover { border-color: var(--jm-primary-400); color: var(--jm-primary-600); }
            .jm-chip--selected {
              background: var(--jm-primary-100); border-color: var(--jm-primary-400);
              color: var(--jm-primary-700);
            }
            .jm-chip__avatar {
              width: 1.25rem; height: 1.25rem; border-radius: 50%; object-fit: cover;
            }
            """;
}
