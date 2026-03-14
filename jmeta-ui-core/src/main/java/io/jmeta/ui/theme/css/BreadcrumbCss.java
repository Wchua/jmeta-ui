package io.jmeta.ui.theme.css;

public final class BreadcrumbCss {
    public static final String CSS = """
            /* ── Breadcrumb ── */
            .jm-breadcrumb { display: flex; align-items: center; gap: 0.3rem; flex-wrap: wrap; font-size: 0.875rem; }
            .jm-breadcrumb__item { display: flex; align-items: center; gap: 0.3rem; color: var(--jm-text-muted); }
            .jm-breadcrumb__item a { color: var(--jm-primary-600); text-decoration: none; }
            .jm-breadcrumb__item a:hover { text-decoration: underline; }
            .jm-breadcrumb__item--active { color: var(--jm-text); font-weight: 500; }
            .jm-breadcrumb__sep { color: var(--jm-text-subtle); font-size: 0.75rem; }
            """;
}
