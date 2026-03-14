package io.jmeta.ui.theme.css;

public final class TooltipCss {
    public static final String CSS = """
            /* ── Tooltip ── */
            .jm-tooltip-wrap { position: relative; display: inline-flex; }
            .jm-tooltip {
              position: absolute; bottom: calc(100% + 6px); left: 50%; transform: translateX(-50%);
              background: hsl(224,22%,14%); color: white;
              padding: 0.375rem 0.625rem; border-radius: var(--jm-radius);
              font-size: 0.75rem; white-space: nowrap; pointer-events: none;
              z-index: var(--jm-z-tooltip);
              opacity: 0; transition: opacity var(--jm-duration-fast) var(--jm-ease);
              box-shadow: var(--jm-shadow-md);
            }
            .jm-tooltip::after {
              content: ''; position: absolute; top: 100%; left: 50%; transform: translateX(-50%);
              border: 4px solid transparent; border-top-color: hsl(224,22%,14%);
            }
            .jm-tooltip-wrap:hover .jm-tooltip { opacity: 1; }
            """;
}
