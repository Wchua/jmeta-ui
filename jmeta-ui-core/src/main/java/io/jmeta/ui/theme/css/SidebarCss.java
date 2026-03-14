package io.jmeta.ui.theme.css;

public final class SidebarCss {
    public static final String CSS = """
            /* ── Sidebar ── */
            .jm-sidebar {
              width: 15rem; background: var(--jm-bg-raised); border-right: 1px solid var(--jm-border);
              padding: var(--jm-space-4) var(--jm-space-3); display: flex; flex-direction: column;
              gap: var(--jm-space-1); height: 100%;
            }
            .jm-sidebar__group { margin-bottom: var(--jm-space-4); }
            .jm-sidebar__group-label {
              font-size: 0.6875rem; font-weight: 700; text-transform: uppercase;
              letter-spacing: 0.08em; color: var(--jm-text-subtle);
              padding: 0 var(--jm-space-3); margin-bottom: var(--jm-space-2);
            }
            .jm-sidebar__item {
              display: flex; align-items: center; gap: var(--jm-space-3);
              padding: 0.5625rem var(--jm-space-3); border-radius: var(--jm-radius);
              font-size: 0.9rem; font-weight: 500; color: var(--jm-text-muted);
              text-decoration: none; cursor: pointer;
              transition: all var(--jm-duration-fast) var(--jm-ease);
            }
            .jm-sidebar__item:hover { background: var(--jm-bg-sunken); color: var(--jm-text); }
            .jm-sidebar__item--active {
              background: var(--jm-primary-50); color: var(--jm-primary-700); font-weight: 600;
            }
            .jm-sidebar__item-icon { width: 1.1rem; text-align: center; flex-shrink: 0; }
            .jm-sidebar__item-badge { margin-left: auto; }
            """;
}
