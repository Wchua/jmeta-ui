package io.jmeta.ui.theme.css;

public final class TabsCss {
    public static final String CSS = """
            /* ── Tabs ── */
            .jm-tabs {}
            .jm-tabs__list {
              display: flex; gap: 0; border-bottom: 2px solid var(--jm-border);
              overflow-x: auto;
            }
            .jm-tabs__tab {
              padding: 0.625rem var(--jm-space-5); border: none; background: none;
              font-size: 0.9rem; font-weight: 500; color: var(--jm-text-muted);
              cursor: pointer; border-bottom: 2px solid transparent;
              margin-bottom: -2px; white-space: nowrap;
              transition: all var(--jm-duration-fast) var(--jm-ease);
            }
            .jm-tabs__tab:hover { color: var(--jm-text); }
            .jm-tabs__tab--active {
              color: var(--jm-primary-600); border-bottom-color: var(--jm-primary-500);
            }
            .jm-tabs__panel { padding: var(--jm-space-5) 0; }
            .jm-tabs--pills .jm-tabs__list {
              gap: var(--jm-space-1); border-bottom: none; padding: var(--jm-space-1);
              background: var(--jm-bg-sunken); border-radius: var(--jm-radius-md);
              display: inline-flex;
            }
            .jm-tabs--pills .jm-tabs__tab {
              border-radius: var(--jm-radius); border-bottom: none; margin-bottom: 0; padding: 0.4rem var(--jm-space-4);
            }
            .jm-tabs--pills .jm-tabs__tab--active {
              background: var(--jm-bg-raised); color: var(--jm-text);
              box-shadow: var(--jm-shadow-sm);
            }
            """;
}
