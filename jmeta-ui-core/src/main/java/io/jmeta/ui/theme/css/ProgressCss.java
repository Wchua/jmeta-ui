package io.jmeta.ui.theme.css;

public final class ProgressCss {
    public static final String CSS = """
            /* ── Progress ── */
            .jm-progress { display: flex; flex-direction: column; gap: var(--jm-space-1); }
            .jm-progress__label { display: flex; justify-content: space-between; font-size: 0.8125rem; }
            .jm-progress__track {
              height: 0.5rem; background: var(--jm-bg-sunken); border-radius: var(--jm-radius-full);
              overflow: hidden;
            }
            .jm-progress--lg .jm-progress__track { height: 0.75rem; }
            .jm-progress__bar {
              height: 100%; background: var(--jm-primary-500); border-radius: var(--jm-radius-full);
              transition: width 0.6s var(--jm-ease);
            }
            .jm-progress__bar--success { background: var(--jm-success-text); }
            .jm-progress__bar--warning { background: var(--jm-warning-text); }
            .jm-progress__bar--danger  { background: var(--jm-danger-text); }
            .jm-progress__bar--striped {
              background-image: linear-gradient(
                45deg,
                rgba(255,255,255,.2) 25%, transparent 25%,
                transparent 50%, rgba(255,255,255,.2) 50%,
                rgba(255,255,255,.2) 75%, transparent 75%, transparent
              );
              background-size: 1rem 1rem;
              animation: jm-progress-stripe 1s linear infinite;
            }
            @keyframes jm-progress-stripe { to { background-position: 1rem 0; } }
            """;
}
