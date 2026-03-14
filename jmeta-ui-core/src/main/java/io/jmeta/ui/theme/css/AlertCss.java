package io.jmeta.ui.theme.css;

public final class AlertCss {
    public static final String CSS = """
            /* ── Alert ── */
            .jm-alert {
              display: flex; align-items: flex-start; gap: var(--jm-space-3);
              padding: var(--jm-space-4) var(--jm-space-5);
              border-radius: var(--jm-radius-md); border: 1px solid transparent;
              font-size: 0.9rem; line-height: 1.5;
            }
            .jm-alert__icon { flex-shrink: 0; font-size: 1.1rem; line-height: 1.5; }
            .jm-alert__body { flex: 1; }
            .jm-alert__title { font-weight: 600; margin-bottom: 0.2rem; }
            .jm-alert--success { background: var(--jm-success-bg); color: var(--jm-success-text); border-color: var(--jm-success-border); }
            .jm-alert--warning { background: var(--jm-warning-bg); color: var(--jm-warning-text); border-color: var(--jm-warning-border); }
            .jm-alert--danger  { background: var(--jm-danger-bg);  color: var(--jm-danger-text);  border-color: var(--jm-danger-border); }
            .jm-alert--info    { background: var(--jm-info-bg);    color: var(--jm-info-text);    border-color: var(--jm-info-border); }
            .jm-alert--dismissible { position: relative; }
            .jm-alert__close {
              background: none; border: none; cursor: pointer; color: currentColor;
              opacity: 0.6; font-size: 1rem; padding: 0.2rem; border-radius: var(--jm-radius-sm);
              transition: opacity var(--jm-duration-fast); line-height: 1;
            }
            .jm-alert__close:hover { opacity: 1; }
            """;
}
