package io.jmeta.ui.theme.css;

public final class CardCss {
    public static final String CSS = """
            /* ── Card ── */
            .jm-card {
              background: var(--jm-bg-raised); border: 1px solid var(--jm-border);
              border-radius: var(--jm-radius-md); box-shadow: var(--jm-shadow-sm);
              overflow: hidden;
            }
            .jm-card--elevated { box-shadow: var(--jm-shadow-md); border-color: transparent; }
            .jm-card--flat     { box-shadow: none; }
            .jm-card--hover {
              transition: transform var(--jm-duration) var(--jm-ease),
                          box-shadow var(--jm-duration) var(--jm-ease);
            }
            .jm-card--hover:hover {
              transform: translateY(-2px); box-shadow: var(--jm-shadow-lg);
            }
            .jm-card__header {
              padding: var(--jm-space-5) var(--jm-space-6);
              border-bottom: 1px solid var(--jm-border);
              display: flex; align-items: center; justify-content: space-between;
            }
            .jm-card__header-title { font-size: 1rem; font-weight: 600; color: var(--jm-text); }
            .jm-card__header-subtitle { font-size: 0.8125rem; color: var(--jm-text-muted); margin-top: 0.125rem; }
            .jm-card__body { padding: var(--jm-space-6); }
            .jm-card__footer {
              padding: var(--jm-space-4) var(--jm-space-6);
              border-top: 1px solid var(--jm-border);
              background: var(--jm-bg-sunken);
              display: flex; align-items: center; gap: var(--jm-space-3);
            }
            .jm-card__image { width: 100%; display: block; object-fit: cover; }
            """;
}
