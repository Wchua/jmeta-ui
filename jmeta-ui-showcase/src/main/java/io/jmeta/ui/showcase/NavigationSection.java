package io.jmeta.ui.showcase;

import io.jmeta.ui.components.display.*;
import io.jmeta.ui.components.form.*;
import io.jmeta.ui.components.layout.*;
import io.jmeta.ui.components.navigation.*;
import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;
import io.jmeta.ui.engine.Slots;

import java.util.List;

public final class NavigationSection implements JMetaTemplate<NavigationSection.Props> {

    public record Props() {
    }

    private final Navbar navbar = new Navbar();
    private final Breadcrumb breadcrumb = new Breadcrumb();
    private final Pagination pagination = new Pagination();
    private final Sidebar sidebar = new Sidebar();
    private final Timeline timeline = new Timeline();
    private final Card card = new Card();
    private final Button btn = new Button();

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<section class=\"sc-section\" id=\"navigation\">");

        ctx.html("<div class=\"sc-section__header\">")
                .html("<h2 class=\"sc-section__title\">Navigation</h2>")
                .html("<p class=\"sc-section__desc\">")
                .html("Navbar, Breadcrumb, Pagination, Sidebar, and Timeline — from the ")
                .html("<code>NavigationComponents</code> facade.")
                .html("</p></div>");

        // ── Navbar ────────────────────────────────────────────────────────
        ctx.render(card, Card.propsBuilder().title("Navbar").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div style=\"margin:-1.5rem;border-radius:0 0 var(--jm-radius-md) var(--jm-radius-md);overflow:hidden\">");
                    ctx.render(navbar,
                            new Navbar.Props("JMeta UI", List.of(
                                    new Navbar.NavLink("#", "Components", true),
                                    new Navbar.NavLink("#", "Templates"),
                                    new Navbar.NavLink("#", "GitHub")
                            )),
                            Slots.builder().slot("end", () -> {
                                ctx.render(btn, Button.propsBuilder()
                                        .label("Get Started")
                                        .size(Button.Size.SM)
                                        .build()
                                );
                            }).build()
                    );
                    ctx.html("</div>");
                }).build()
        );

        // ── Breadcrumb + Pagination ───────────────────────────────────────
        ctx.html("<div class=\"sc-grid sc-grid--2\">");

        ctx.render(card, Card.propsBuilder().title("Breadcrumb").build(),
                Slots.builder().slot("body", () ->
                        ctx.render(breadcrumb, new Breadcrumb.Props(List.of(
                                new Breadcrumb.Item("Home", "#"),
                                new Breadcrumb.Item("Components", "#"),
                                new Breadcrumb.Item("Navigation")
                        )))
                ).build()
        );

        ctx.render(card, Card.propsBuilder().title("Pagination").build(),
                Slots.builder().slot("body", () ->
                        ctx.render(pagination, new Pagination.Props(3, 9))
                ).build()
        );

        ctx.html("</div>");

        // ── Sidebar + Timeline ────────────────────────────────────────────
        ctx.html("<div class=\"sc-grid sc-grid--2\">");

        ctx.render(card, Card.propsBuilder().title("Sidebar").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div style=\"margin:-1.5rem;height:280px;display:flex;overflow:hidden;border-radius:0 0 var(--jm-radius-md) var(--jm-radius-md)\">");
                    ctx.render(sidebar, new Sidebar.Props(List.of(
                            new Sidebar.Group("Main", List.of(
                                    new Sidebar.Item("Dashboard", "⌂", "#", true),
                                    new Sidebar.Item("Projects", "📦", "#", false, "3"),
                                    new Sidebar.Item("Team", "👥", "#")
                            )),
                            new Sidebar.Group("Settings", List.of(
                                    new Sidebar.Item("Preferences", "⚙", "#"),
                                    new Sidebar.Item("API Keys", "🔑", "#")
                            ))
                    )));
                    ctx.html("<div style=\"flex:1;padding:1.25rem;background:var(--jm-bg);font-size:.875rem;color:var(--jm-text-muted)\">")
                            .text("Content area")
                            .html("</div>");
                    ctx.html("</div>");
                }).build()
        );

        ctx.render(card, Card.propsBuilder().title("Timeline").build(),
                Slots.builder().slot("body", () ->
                        ctx.render(timeline, new Timeline.Props(List.of(
                                new Timeline.Event(
                                        "Deployed to production",
                                        "Today at 14:32 · Alice Lim",
                                        "v1.4.2 rolled out with zero downtime.",
                                        Timeline.DotVariant.SUCCESS
                                ),
                                new Timeline.Event(
                                        "Pull request merged",
                                        "Today at 11:18 · Bob Martin",
                                        null
                                ),
                                new Timeline.Event(
                                        "Build failed",
                                        "Yesterday at 19:05",
                                        "NullPointerException in RenderContext.slot()",
                                        Timeline.DotVariant.DANGER
                                ),
                                new Timeline.Event(
                                        "Repository created",
                                        "Jan 8, 2025",
                                        null
                                )
                        )))
                ).build()
        );

        ctx.html("</div>");
        ctx.html("</section>");
    }
}
