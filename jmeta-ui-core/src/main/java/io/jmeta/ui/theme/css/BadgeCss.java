package io.jmeta.ui.theme.css;

public final class BadgeCss {
    public static final String CSS = """
            /* ── Badge ── */
            .jm-badge {
              display: inline-flex; align-items: center; gap: 0.3rem;
              padding: 0.2rem 0.6rem; border-radius: var(--jm-radius-full);
              font-size: 0.75rem; font-weight: 600; letter-spacing: 0.01em; line-height: 1.4;
              border: 1px solid transparent;
            }
            .jm-badge--dot::before {
              content: ''; width: 6px; height: 6px; border-radius: 50%;
              background: currentColor; opacity: 0.7;
            }
            .jm-badge--primary   { background: var(--jm-primary-100); color: var(--jm-primary-700); border-color: var(--jm-primary-200); }
            .jm-badge--success   { background: var(--jm-success-bg);   color: var(--jm-success-text);  border-color: var(--jm-success-border); }
            .jm-badge--warning   { background: var(--jm-warning-bg);   color: var(--jm-warning-text);  border-color: var(--jm-warning-border); }
            .jm-badge--danger    { background: var(--jm-danger-bg);    color: var(--jm-danger-text);   border-color: var(--jm-danger-border); }
            .jm-badge--info      { background: var(--jm-info-bg);      color: var(--jm-info-text);     border-color: var(--jm-info-border); }
            .jm-badge--neutral   { background: var(--jm-bg-sunken);    color: var(--jm-text-muted);    border-color: var(--jm-border); }
            """;
}
