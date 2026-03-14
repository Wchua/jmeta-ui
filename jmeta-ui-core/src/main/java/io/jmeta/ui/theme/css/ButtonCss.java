package io.jmeta.ui.theme.css;

public final class ButtonCss {
    public static final String CSS = """
            /* ── Button ── */
            .jm-btn {
              display: inline-flex; align-items: center; justify-content: center; gap: var(--jm-space-2);
              padding: 0.5625rem var(--jm-space-4);
              font-family: var(--jm-font-sans); font-size: 0.875rem; font-weight: 500; line-height: 1;
              border: 1.5px solid transparent; border-radius: var(--jm-radius);
              cursor: pointer; text-decoration: none; white-space: nowrap;
              transition: all var(--jm-duration) var(--jm-ease);
              outline-offset: 2px; position: relative; overflow: hidden;
            }
            .jm-btn:focus-visible { outline: 2px solid var(--jm-primary-500); }
            .jm-btn:disabled, .jm-btn--disabled {
              opacity: 0.48; cursor: not-allowed; pointer-events: none;
            }
            .jm-btn--sm { padding: 0.375rem var(--jm-space-3); font-size: 0.8125rem; }
            .jm-btn--lg { padding: 0.75rem var(--jm-space-6); font-size: 1rem; }
            .jm-btn--icon { padding: 0.5625rem; aspect-ratio: 1; }
            
            .jm-btn--primary {
              background: var(--jm-primary-500); color: white; border-color: var(--jm-primary-500);
              box-shadow: 0 1px 3px rgba(0,0,0,0.12), inset 0 1px 0 rgba(255,255,255,0.15);
            }
            .jm-btn--primary:hover {
              background: var(--jm-primary-600); border-color: var(--jm-primary-600);
              box-shadow: 0 4px 12px rgba(0,0,0,0.18), inset 0 1px 0 rgba(255,255,255,0.15);
              transform: translateY(-1px);
            }
            .jm-btn--primary:active { transform: translateY(0); }
            
            .jm-btn--secondary {
              background: var(--jm-bg-raised); color: var(--jm-text);
              border-color: var(--jm-border-strong);
              box-shadow: var(--jm-shadow-sm);
            }
            .jm-btn--secondary:hover {
              background: var(--jm-bg-sunken); border-color: var(--jm-primary-300);
              transform: translateY(-1px); box-shadow: var(--jm-shadow);
            }
            
            .jm-btn--danger {
              background: var(--jm-danger-text); color: white; border-color: var(--jm-danger-text);
            }
            .jm-btn--danger:hover { filter: brightness(1.1); transform: translateY(-1px); }
            
            .jm-btn--ghost {
              background: transparent; color: var(--jm-primary-500); border-color: transparent;
            }
            .jm-btn--ghost:hover {
              background: var(--jm-primary-50); border-color: var(--jm-primary-200);
            }
            
            .jm-btn--outline {
              background: transparent; color: var(--jm-primary-500); border-color: var(--jm-primary-400);
            }
            .jm-btn--outline:hover {
              background: var(--jm-primary-50); border-color: var(--jm-primary-500);
            }
            
            .jm-btn--loading .jm-btn__spinner {
              width: 0.875rem; height: 0.875rem;
              border: 2px solid currentColor; border-top-color: transparent;
              border-radius: 50%; animation: jm-spin 0.7s linear infinite;
            }
            """;
}
