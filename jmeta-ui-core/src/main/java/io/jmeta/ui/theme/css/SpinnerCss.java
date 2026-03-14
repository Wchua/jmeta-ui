package io.jmeta.ui.theme.css;

public final class SpinnerCss {
    public static final String CSS = """
            /* ── Spinner ── */
            @keyframes jm-spin { to { transform: rotate(360deg); } }
            .jm-spinner {
              display: inline-block; border-radius: 50%;
              border: 2.5px solid var(--jm-border-strong);
              border-top-color: var(--jm-primary-500);
              animation: jm-spin 0.7s linear infinite;
            }
            .jm-spinner--xs  { width: 1rem;   height: 1rem; }
            .jm-spinner--sm  { width: 1.25rem; height: 1.25rem; }
            .jm-spinner--md  { width: 1.75rem; height: 1.75rem; border-width: 3px; }
            .jm-spinner--lg  { width: 2.5rem;  height: 2.5rem;  border-width: 3.5px; }
            .jm-spinner--primary { border-top-color: var(--jm-primary-500); }
            .jm-spinner--white   { border-color: rgba(255,255,255,0.3); border-top-color: white; }
            """;
}
