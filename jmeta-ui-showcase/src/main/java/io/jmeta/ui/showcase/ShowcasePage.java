package io.jmeta.ui.showcase;


import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;
import io.jmeta.ui.engine.Slots;
import io.jmeta.ui.theme.Theme;

import java.util.List;

/**
 * The root showcase page template.
 * Composes DocsShell + all section templates entirely via JMetaTemplate.
 */
public final class ShowcasePage implements JMetaTemplate<ShowcasePage.Props> {

    public record Props() {
    }

    // ── Child templates ───────────────────────────────────────────────────
    private final DocsShell shell = new DocsShell();
    private final HeroSection hero = new HeroSection();
    private final ButtonSection buttons = new ButtonSection();
    private final FormSection forms = new FormSection();
    private final DisplaySection display = new DisplaySection();
    private final LayoutSection layout = new LayoutSection();
    private final NavigationSection navigation = new NavigationSection();

    @Override
    public void render(Props props, RenderContext ctx) {
        // Build the nav groups for the sidebar
        var navGroups = List.of(
                new DocsShell.NavGroup("Foundation", List.of(
                        new DocsShell.NavItem("#buttons", "Button"),
                        new DocsShell.NavItem("#forms", "Form Controls")
                )),
                new DocsShell.NavGroup("Display", List.of(
                        new DocsShell.NavItem("#display-badge", "Badge / Avatar"),
                        new DocsShell.NavItem("#display-progress", "Progress / Spinner"),
                        new DocsShell.NavItem("#display-stat", "Stat Card")
                )),
                new DocsShell.NavGroup("Layout", List.of(
                        new DocsShell.NavItem("#layout-card", "Card"),
                        new DocsShell.NavItem("#layout-alert", "Alert"),
                        new DocsShell.NavItem("#layout-table", "Table"),
                        new DocsShell.NavItem("#layout-modal", "Modal"),
                        new DocsShell.NavItem("#layout-accordion", "Accordion"),
                        new DocsShell.NavItem("#layout-tabs", "Tabs")
                )),
                new DocsShell.NavGroup("Navigation", List.of(
                        new DocsShell.NavItem("#navigation-navbar", "Navbar"),
                        new DocsShell.NavItem("#navigation-breadcrumb", "Breadcrumb"),
                        new DocsShell.NavItem("#navigation-pagination", "Pagination"),
                        new DocsShell.NavItem("#navigation-sidebar", "Sidebar"),
                        new DocsShell.NavItem("#navigation-timeline", "Timeline")
                ))
        );

        ctx.render(shell,
                new DocsShell.Props("Component Showcase", navGroups, Theme.light()),
                Slots.builder()
                        .slot("content", () -> {
                            // Hero banner
                            ctx.render(hero, new HeroSection.Props());

                            // All sections inside the content wrapper
                            ctx.html("<div class=\"sc-content\">");
                            ctx.render(buttons, new ButtonSection.Props());
                            ctx.render(forms, new FormSection.Props());
                            ctx.render(display, new DisplaySection.Props());
                            ctx.render(layout, new LayoutSection.Props());
                            ctx.render(navigation, new NavigationSection.Props());
                            ctx.html("</div>");
                        })
                        .build()
        );
    }
}