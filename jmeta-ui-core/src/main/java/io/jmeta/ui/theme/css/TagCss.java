package io.jmeta.ui.theme.css;

public final class TagCss {
    public static final String CSS = """
            /* ── Tag ── */
            .jm-tag {
              display: inline-flex; align-items: center; gap: 0.35rem;
              padding: 0.25rem 0.625rem; border-radius: var(--jm-radius);
              font-size: 0.8125rem; font-weight: 500; line-height: 1.4;
              background: var(--jm-bg-sunken); color: var(--jm-text-muted);
              border: 1px solid var(--jm-border-strong);
            }
            .jm-tag--primary { background: var(--jm-primary-100); color: var(--jm-primary-700); border-color: var(--jm-primary-200); }
            .jm-tag__remove {
              background: none; border: none; cursor: pointer; color: currentColor;
              opacity: 0.6; padding: 0; line-height: 1; font-size: 1rem;
              display: flex; align-items: center; border-radius: var(--jm-radius-sm);
            }
            .jm-tag__remove:hover { opacity: 1; }
            """;
}
