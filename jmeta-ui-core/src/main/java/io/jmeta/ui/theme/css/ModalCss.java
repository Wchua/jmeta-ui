package io.jmeta.ui.theme.css;

public final class ModalCss {
    public static final String CSS = """
            /* ── Modal ── */
            .jm-modal-backdrop {
              position: fixed; inset: 0; background: rgba(0,0,0,0.5);
              backdrop-filter: blur(4px); display: flex; align-items: center; justify-content: center;
              z-index: var(--jm-z-modal); padding: var(--jm-space-4);
            }
            .jm-modal {
              background: var(--jm-bg-raised); border-radius: var(--jm-radius-lg);
              box-shadow: var(--jm-shadow-lg); width: 100%; max-width: 28rem;
              overflow: hidden; animation: jm-modal-in 0.25s var(--jm-ease-spring);
            }
            @keyframes jm-modal-in {
              from { opacity: 0; transform: scale(0.95) translateY(8px); }
              to   { opacity: 1; transform: scale(1) translateY(0); }
            }
            .jm-modal--sm  { max-width: 20rem; }
            .jm-modal--lg  { max-width: 40rem; }
            .jm-modal--xl  { max-width: 56rem; }
            .jm-modal__header {
              padding: var(--jm-space-5) var(--jm-space-6);
              border-bottom: 1px solid var(--jm-border);
              display: flex; align-items: center; justify-content: space-between;
            }
            .jm-modal__title { font-size: 1.0625rem; font-weight: 600; }
            .jm-modal__close {
              background: none; border: none; cursor: pointer; color: var(--jm-text-muted);
              font-size: 1.25rem; padding: 0.25rem; border-radius: var(--jm-radius-sm);
              line-height: 1; transition: color var(--jm-duration-fast);
            }
            .jm-modal__close:hover { color: var(--jm-text); }
            .jm-modal__body { padding: var(--jm-space-6); }
            .jm-modal__footer {
              padding: var(--jm-space-4) var(--jm-space-6);
              border-top: 1px solid var(--jm-border);
              display: flex; justify-content: flex-end; gap: var(--jm-space-3);
              background: var(--jm-bg-sunken);
            }
            """;
}
