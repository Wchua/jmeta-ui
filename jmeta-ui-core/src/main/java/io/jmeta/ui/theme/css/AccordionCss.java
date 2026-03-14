package io.jmeta.ui.theme.css;

public final class AccordionCss {
    public static final String CSS = """
            /* ── Accordion ── */
            .jm-accordion { border: 1px solid var(--jm-border); border-radius: var(--jm-radius-md); overflow: hidden; }
            .jm-accordion__item { border-bottom: 1px solid var(--jm-border); }
            .jm-accordion__item:last-child { border-bottom: none; }
            .jm-accordion__trigger {
              width: 100%; display: flex; align-items: center; justify-content: space-between;
              padding: var(--jm-space-4) var(--jm-space-5);
              background: var(--jm-bg-raised); border: none; cursor: pointer;
              font-size: 0.9375rem; font-weight: 500; color: var(--jm-text);
              text-align: left; transition: background var(--jm-duration-fast) var(--jm-ease);
            }
            .jm-accordion__trigger:hover { background: var(--jm-bg-sunken); }
            .jm-accordion__icon {
              transition: transform var(--jm-duration) var(--jm-ease);
              font-size: 0.75rem; color: var(--jm-text-muted);
            }
            .jm-accordion__item--open .jm-accordion__icon { transform: rotate(180deg); }
            .jm-accordion__body {
              padding: var(--jm-space-4) var(--jm-space-5);
              background: var(--jm-bg-raised); color: var(--jm-text-muted);
              border-top: 1px solid var(--jm-border);
              display: none;
            }
            .jm-accordion__item--open .jm-accordion__body { display: block; }
            """;
}
