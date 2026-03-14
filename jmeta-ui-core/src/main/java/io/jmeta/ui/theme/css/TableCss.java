package io.jmeta.ui.theme.css;

public final class TableCss {
    public static final String CSS = """
            /* ── Table ── */
            .jm-table-wrap {
              width: 100%; overflow-x: auto; border-radius: var(--jm-radius-md);
              border: 1px solid var(--jm-border); box-shadow: var(--jm-shadow-sm);
            }
            .jm-table { width: 100%; border-collapse: collapse; font-size: 0.875rem; }
            .jm-table thead { background: var(--jm-bg-sunken); }
            .jm-table th {
              padding: var(--jm-space-3) var(--jm-space-4);
              text-align: left; font-size: 0.75rem; font-weight: 600;
              color: var(--jm-text-muted); text-transform: uppercase; letter-spacing: 0.06em;
              border-bottom: 1px solid var(--jm-border-strong); white-space: nowrap;
            }
            .jm-table td {
              padding: var(--jm-space-3) var(--jm-space-4);
              border-bottom: 1px solid var(--jm-border); color: var(--jm-text);
              vertical-align: middle;
            }
            .jm-table tbody tr:last-child td { border-bottom: none; }
            .jm-table--striped tbody tr:nth-child(even) td { background: var(--jm-bg-sunken); }
            .jm-table--hover tbody tr { transition: background var(--jm-duration-fast) var(--jm-ease); }
            .jm-table--hover tbody tr:hover td { background: var(--jm-primary-50); }
            .jm-table__sort-btn {
              background: none; border: none; cursor: pointer; padding: 0; margin-left: 0.3rem;
              color: var(--jm-text-subtle); font-size: 0.65rem;
            }
            """;
}
