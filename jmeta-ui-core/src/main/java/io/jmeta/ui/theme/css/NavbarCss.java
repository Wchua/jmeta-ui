package io.jmeta.ui.theme.css;

public final class NavbarCss {
    public static final String CSS = """
            /* ── Navbar ── */
            .jm-navbar {
              display: flex; align-items: center; justify-content: space-between;
              padding: 0 var(--jm-space-6); height: 3.5rem;
              background: var(--jm-bg-raised); border-bottom: 1px solid var(--jm-border);
              box-shadow: var(--jm-shadow-sm); position: sticky; top: 0;
              z-index: var(--jm-z-sticky);
            }
            .jm-navbar__brand {
              font-family: var(--jm-font-display); font-size: 1.25rem; color: var(--jm-text);
              text-decoration: none; display: flex; align-items: center; gap: var(--jm-space-2);
            }
            .jm-navbar__nav { display: flex; align-items: center; gap: var(--jm-space-1); }
            .jm-navbar__link {
              padding: 0.375rem var(--jm-space-3); border-radius: var(--jm-radius);
              font-size: 0.9rem; font-weight: 500; color: var(--jm-text-muted);
              text-decoration: none; transition: all var(--jm-duration-fast) var(--jm-ease);
            }
            .jm-navbar__link:hover { color: var(--jm-text); background: var(--jm-bg-sunken); }
            .jm-navbar__link--active { color: var(--jm-primary-600); background: var(--jm-primary-50); }
            .jm-navbar__end { display: flex; align-items: center; gap: var(--jm-space-3); }
            """;
}
