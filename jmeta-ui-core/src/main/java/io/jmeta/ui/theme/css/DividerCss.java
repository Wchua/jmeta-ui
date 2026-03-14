package io.jmeta.ui.theme.css;

public final class DividerCss {
    public static final String CSS = """
            /* ── Divider ── */
            .jm-divider {
              display: flex; align-items: center; gap: var(--jm-space-3);
              color: var(--jm-text-subtle); font-size: 0.8125rem;
              margin: var(--jm-space-4) 0;
            }
            .jm-divider::before, .jm-divider::after {
              content: ''; flex: 1; height: 1px; background: var(--jm-border);
            }
            .jm-divider--vertical {
              display: inline-block; width: 1px; height: 1em;
              background: var(--jm-border); margin: 0 var(--jm-space-3); vertical-align: middle;
            }
            """;
}
