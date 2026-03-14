package io.jmeta.ui.theme.css;

public final class PaginationCss {
    public static final String CSS = """
            /* ── Pagination ── */
            .jm-pagination { display: flex; align-items: center; gap: var(--jm-space-1); }
            .jm-pagination__btn {
              display: inline-flex; align-items: center; justify-content: center;
              width: 2rem; height: 2rem; border-radius: var(--jm-radius);
              font-size: 0.875rem; font-weight: 500; cursor: pointer;
              background: transparent; border: 1.5px solid transparent; color: var(--jm-text);
              transition: all var(--jm-duration-fast) var(--jm-ease);
            }
            .jm-pagination__btn:hover { background: var(--jm-bg-sunken); border-color: var(--jm-border); }
            .jm-pagination__btn--active {
              background: var(--jm-primary-500); color: white; border-color: var(--jm-primary-500);
            }
            .jm-pagination__btn--active:hover { background: var(--jm-primary-600); }
            .jm-pagination__btn:disabled { opacity: 0.4; cursor: not-allowed; }
            .jm-pagination__ellipsis { padding: 0 0.25rem; color: var(--jm-text-muted); }
            """;
}
