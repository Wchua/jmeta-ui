package io.jmeta.ui.showcase;

import io.jmeta.ui.components.display.*;
import io.jmeta.ui.components.form.*;
import io.jmeta.ui.components.layout.*;
import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;
import io.jmeta.ui.engine.Slots;

import java.util.List;

public final class LayoutSection implements JMetaTemplate<LayoutSection.Props> {

    public record Props() {
    }

    private final Card card = new Card();
    private final Alert alert = new Alert();
    private final Table table = new Table();
    private final Modal modal = new Modal();
    private final Accordion accordion = new Accordion();
    private final Tabs tabs = new Tabs();
    private final Badge badge = new Badge();
    private final Avatar avatar = new Avatar();
    private final Button btn = new Button();
    private final Input input = new Input();

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<section class=\"sc-section\" id=\"layout\">");
        ctx.html("<div class=\"sc-section__header\">")
                .html("<h2 class=\"sc-section__title\">Layout</h2>")
                .html("<p class=\"sc-section__desc\">")
                .html("Card, Alert, Table, Modal, Accordion, Tabs. ")
                .html("All layout components support <code>Slots</code> projection for header, body, footer slots.")
                .html("</p></div>");

        // ── Card variants ─────────────────────────────────────────────────
        ctx.html("<div id=\"layout-card\" class=\"sc-grid\" style=\"margin-bottom:1rem\">");

        ctx.render(card, Card.propsBuilder()
                        .title("Default Card")
                        .subtitle("header / body / footer slots")
                        .build(),
                Slots.builder()
                        .slot("actions", () ->
                                ctx.render(badge, new Badge.Props("New", Badge.Variant.PRIMARY))
                        )
                        .slot("body", () ->
                                ctx.html("<p style=\"color:var(--jm-text-muted);font-size:.9rem\">")
                                        .html("Each card uses named slots projected from parent. ")
                                        .html("The <code style=\"font-family:var(--jm-font-mono);font-size:.875em\">Slots</code> controls what goes where.")
                                        .html("</p>")
                        )
                        .slot("footer", () -> {
                            ctx.render(btn, Button.propsBuilder().label("Save").size(Button.Size.SM).build());
                            ctx.render(btn, Button.propsBuilder().label("Cancel").variant(Button.Variant.SECONDARY).size(Button.Size.SM).build());
                        })
                        .build()
        );

        ctx.render(card, Card.propsBuilder()
                        .title("Elevated + Hover")
                        .subtitle("Lifts on mouse enter")
                        .style(Card.Style.ELEVATED)
                        .build(),
                Slots.builder().slot("body", () ->
                        ctx.html("<p style=\"color:var(--jm-text-muted);font-size:.9rem\">")
                                .html("The <code style=\"font-family:var(--jm-font-mono);font-size:.875em\">HOVER</code> style adds translateY on :hover.")
                                .html("</p>")
                ).build()
        );

        ctx.render(card, Card.propsBuilder()
                        .title("Flat Card")
                        .style(Card.Style.FLAT)
                        .build(),
                Slots.builder().slot("body", () ->
                        ctx.html("<p style=\"color:var(--jm-text-muted);font-size:.9rem\">")
                                .html("No shadow. Clean for use inside modals or panels.")
                                .html("</p>")
                ).build()
        );

        ctx.html("</div>");

        // ── Alerts ────────────────────────────────────────────────────────
        ctx.html("<div id=\"layout-alert\" style=\"display:flex;flex-direction:column;gap:.75rem;margin-bottom:1rem\">");
        ctx.render(alert, new Alert.Props("Deployment successful",
                "Your application has been deployed to production at 14:32 UTC.",
                Alert.Variant.SUCCESS, false)
        );
        ctx.render(alert, new Alert.Props("Storage almost full",
                "You've used 89% of your 5 GB storage quota. Consider upgrading your plan.",
                Alert.Variant.WARNING, true)
        );
        ctx.render(alert, new Alert.Props("Build failed",
                "Compilation error in PageTemplate.java:42 — check your props.",
                Alert.Variant.DANGER, false)
        );
        ctx.render(alert, new Alert.Props(
                "JMeta UI 1.1 is available. View changelog →",
                Alert.Variant.INFO)
        );
        ctx.html("</div>");

        // ── Table ─────────────────────────────────────────────────────────
        record Member(String initials, String color, String name, String role, String status, String joined) {
        }
        List<Member> members = List.of(
                new Member("AL", "hsl(221,72%,50%)", "Alice Lim", "Engineer", "Active", "Jan 2024"),
                new Member("BM", "hsl(262,60%,52%)", "Bob Martin", "Designer", "Away", "Mar 2024"),
                new Member("CN", "hsl(0,65%,50%)", "Clara Novak", "Product", "Offline", "Jun 2024"),
                new Member("DK", "hsl(142,55%,36%)", "David Kim", "Infra", "Active", "Sep 2024")
        );

        ctx.html("<div id=\"layout-table\" style=\"margin-bottom:1rem\"></div>");
        ctx.render(table,
                new Table.Props(
                        List.of(
                                new Table.Column("name", "Name", true),
                                new Table.Column("role", "Role", false),
                                new Table.Column("status", "Status", false),
                                new Table.Column("joined", "Joined", true)
                        ),
                        List.of() /* rows handled by slot */,
                        true, true, false
                ),
                Slots.builder().slot("body", () -> {
                    for (var m : members) {
                        Badge.Variant bv = switch (m.status()) {
                            case "Active" -> Badge.Variant.SUCCESS;
                            case "Away" -> Badge.Variant.WARNING;
                            default -> Badge.Variant.DANGER;
                        };
                        ctx.html("<tr>");
                        // Name cell — uses capture to build HTML string
                        String nameCell = ctx.capture(c -> {
                            c.html("<div style=\"display:flex;align-items:center;gap:.75rem\">");
                            c.html("<div class=\"jm-avatar jm-avatar--sm\" style=\"background:")
                                    .html(m.color()).html(";color:white\">").text(m.initials()).html("</div>");
                            c.text(m.name());
                            c.html("</div>");
                        });
                        ctx.html("<td>").html(nameCell).html("</td>");
                        ctx.html("<td style=\"color:var(--jm-text-muted)\">").text(m.role()).html("</td>");
                        String badgeHtml = ctx.capture(c ->
                                c.render(badge, new Badge.Props(m.status(), bv, true))
                        );
                        ctx.html("<td>").html(badgeHtml).html("</td>");
                        ctx.html("<td style=\"color:var(--jm-text-muted)\">").text(m.joined()).html("</td>");
                        ctx.html("</tr>");
                    }
                }).build()
        );

        // ── Modal trigger ─────────────────────────────────────────────────
        ctx.html("<div id=\"layout-modal\" style=\"margin:1rem 0\">");
        ctx.render(btn, Button.propsBuilder()
                .label("Open Modal")
                .variant(Button.Variant.PRIMARY)
                .extraCss("sc-open-modal")
                .build()
        );
        ctx.html("</div>");

        // Modal itself (hidden)
        ctx.html("<div class=\"jm-modal-backdrop\" id=\"demo-modal\" style=\"display:none\">");
        ctx.render(modal, new Modal.Props("Delete Workspace", Modal.Size.MD, true),
                Slots.builder()
                        .slot("body", () -> {
                            ctx.render(alert, new Alert.Props(
                                    "This action cannot be undone.", Alert.Variant.DANGER)
                            );
                            ctx.html("<p style=\"color:var(--jm-text-muted);margin-top:1rem\">")
                                    .html("All projects, templates, and members will be permanently removed. Type DELETE to confirm.")
                                    .html("</p>");
                            ctx.html("<div style=\"margin-top:1rem\">");
                            ctx.render(input, Input.propsBuilder()
                                    .placeholder("Type DELETE to confirm").build()
                            );
                            ctx.html("</div>");
                        })
                        .slot("footer", () -> {
                            ctx.render(btn, Button.secondary("Cancel"));
                            ctx.render(btn, Button.danger("Delete Workspace"));
                        })
                        .build()
        );
        ctx.html("</div>");

        ctx.html("<script>document.querySelector('.sc-open-modal').addEventListener('click',()=>document.getElementById('demo-modal').style.display='flex');</script>");

        // ── Accordion + Tabs side by side ─────────────────────────────────
        ctx.html("<div id=\"layout-accordion\" class=\"sc-grid sc-grid--2\" style=\"margin-top:1rem\">");

        ctx.render(accordion, new Accordion.Props(List.of(
                new Accordion.Item(
                        "What is JMeta UI?",
                        "A typesafe component library built entirely with Java records and the JMetaTemplate<P> interface. No JSP, no Thymeleaf, no code generation.",
                        true
                ),
                new Accordion.Item(
                        "How does slot projection work?",
                        "Pass a Slots with named Runnable blocks to ctx.render(template, props, slots). The template calls ctx.slot(\"name\") to project them."
                ),
                new Accordion.Item(
                        "Is it compatible with Spring/Quarkus/jmeta?",
                        "Yes. The engine renders to any Writer or OutputStream, so it integrates with any Java HTTP stack."
                )
        )));

        ctx.render(tabs, new Tabs.Props(
                        List.of(
                                new Tabs.Tab("overview", "Overview", true),
                                new Tabs.Tab("analytics", "Analytics"),
                                new Tabs.Tab("settings", "Settings"),
                                new Tabs.Tab("api", "API")
                        ),
                        Tabs.Style.LINE
                ), Slots.builder()
                        .slot("panels", () ->
                                ctx.html("<div class=\"jm-tabs__panel\" style=\"color:var(--jm-text-muted);font-size:.9rem\">")
                                        .html("Overview panel content. Switch tabs to navigate sections.")
                                        .html("</div>")
                        )
                        .build()
        );

        ctx.html("</div>");

        ctx.html("</section>");
    }
}