package io.jmeta.ui.showcase;


import io.jmeta.ui.components.display.*;
import io.jmeta.ui.components.layout.*;
import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;
import io.jmeta.ui.engine.Slots;

import java.util.List;

public final class DisplaySection implements JMetaTemplate<DisplaySection.Props> {

    public record Props() {
    }

    private final Badge badge = new Badge();
    private final Avatar avatar = new Avatar();
    private final Progress progress = new Progress();
    private final Spinner spinner = new Spinner();
    private final StatCard stat = new StatCard();
    private final Card card = new Card();

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<section class=\"sc-section\" id=\"display\">");
        ctx.html("<div class=\"sc-section__header\">")
                .html("<h2 class=\"sc-section__title\">Display</h2>")
                .html("<p class=\"sc-section__desc\">")
                .html("Badge, Avatar, Progress, Spinner, and Stat Card — built with ")
                .html("<code>DisplayComponents</code> facade.")
                .html("</p></div>");

        // ── Stat Cards row ─────────────────────────────────────────────────
        ctx.html("<div id=\"display-stat\"></div>");
        ctx.html("<div class=\"sc-grid sc-grid--4\" style=\"margin-bottom:1rem\">");
        ctx.render(stat, new StatCard.Props("Total Revenue", "$48,295", "12.4% from last month", true, null));
        ctx.render(stat, new StatCard.Props("Active Users", "3,842", "8.1% growth", true, null));
        ctx.render(stat, new StatCard.Props("Churn Rate", "2.4%", "0.3% this week", false, null));
        ctx.render(stat, new StatCard.Props("Open Issues", "17", "4 new today", false, null));
        ctx.html("</div>");

        ctx.html("<div class=\"sc-grid sc-grid--2\">");

        // Badge variants
        ctx.html("<div id=\"display-badge\">");
        ctx.render(card, Card.propsBuilder().title("Badge — variants & dot").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div class=\"sc-demo__body\" style=\"flex-direction:column;gap:.75rem\">");
                    ctx.html("<div style=\"display:flex;flex-wrap:wrap;gap:.5rem\">");
                    for (var v : Badge.Variant.values()) {
                        ctx.render(badge, new Badge.Props(capitalize(v.name()), v));
                    }
                    ctx.html("</div>");
                    ctx.html("<div style=\"display:flex;flex-wrap:wrap;gap:.5rem\">");
                    ctx.render(badge, new Badge.Props("Active", Badge.Variant.SUCCESS, true));
                    ctx.render(badge, new Badge.Props("Pending", Badge.Variant.WARNING, true));
                    ctx.render(badge, new Badge.Props("Offline", Badge.Variant.DANGER, true));
                    ctx.render(badge, new Badge.Props("Syncing", Badge.Variant.INFO, true));
                    ctx.html("</div>");
                    ctx.html("</div>");
                }).build()
        );
        ctx.html("</div>");

        // Avatar sizes + group
        ctx.render(card, Card.propsBuilder().title("Avatar — sizes & group").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div style=\"display:flex;flex-direction:column;gap:1.25rem\">");

                    // Sizes
                    ctx.html("<div style=\"display:flex;align-items:center;gap:.75rem\">");
                    List<Avatar.Size> sizes = List.of(
                            Avatar.Size.XS, Avatar.Size.SM,
                            Avatar.Size.MD, Avatar.Size.LG, Avatar.Size.XL
                    );
                    List<String> initials = List.of("AB", "CD", "EF", "GH", "IJ");
                    for (int i = 0; i < sizes.size(); i++) {
                        int fi = i;
                        ctx.render(avatar, Avatar.propsBuilder()
                                .initials(initials.get(fi)).size(sizes.get(fi)).build()
                        );
                    }
                    ctx.html("</div>");

                    // Group
                    ctx.html("<div class=\"jm-avatar-group\">");
                    record Av(String init, String color) {
                    }
                    List<Av> avs = List.of(
                            new Av("AL", "hsl(221,72%,50%)"),
                            new Av("BM", "hsl(262,60%,52%)"),
                            new Av("CN", "hsl(142,55%,36%)"),
                            new Av("+4", "hsl(32,90%,40%)")
                    );
                    avs.forEach(a ->
                            ctx.html("<div class=\"jm-avatar jm-avatar--md\" style=\"background:")
                                    .html(a.color()).html(";color:white\">").text(a.init()).html("</div>")
                    );
                    ctx.html("</div>");

                    // Square
                    ctx.html("<div style=\"display:flex;gap:.5rem\">");
                    ctx.render(avatar, Avatar.propsBuilder().initials("JD").square().build());
                    ctx.render(avatar, Avatar.propsBuilder().initials("KE").square().build());
                    ctx.html("</div>");

                    ctx.html("</div>");
                }).build()
        );

        // Progress bars
        ctx.html("<div id=\"display-progress\">");
        ctx.render(card, Card.propsBuilder().title("Progress").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div style=\"display:flex;flex-direction:column;gap:1rem\">");
                    ctx.render(progress, Progress.propsBuilder()
                            .value(67).label("Uploading files").showValue().build()
                    );
                    ctx.render(progress, Progress.propsBuilder()
                            .value(92).label("Storage used").showValue()
                            .variant(Progress.Variant.DANGER).build()
                    );
                    ctx.render(progress, Progress.propsBuilder()
                            .value(100).label("Build success").showValue()
                            .variant(Progress.Variant.SUCCESS).build()
                    );
                    ctx.render(progress, Progress.propsBuilder()
                            .value(45).large().striped().build()
                    );
                    ctx.html("</div>");
                }).build()
        );
        ctx.html("</div>");

        // Spinners
        ctx.render(card, Card.propsBuilder().title("Spinner").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div class=\"sc-demo__body sc-demo__body--vcenter\">");
                    ctx.render(spinner, new Spinner.Props(Spinner.Size.XS, false));
                    ctx.render(spinner, new Spinner.Props(Spinner.Size.SM, false));
                    ctx.render(spinner, new Spinner.Props(Spinner.Size.MD, false));
                    ctx.render(spinner, new Spinner.Props(Spinner.Size.LG, false));
                    ctx.html("<button class=\"jm-btn jm-btn--primary jm-btn--loading\">")
                            .html("<span class=\"jm-btn__spinner\"></span> Processing")
                            .html("</button>");
                    ctx.html("</div>");
                }).build()
        );

        ctx.html("</div></section>");
    }

    private static String capitalize(String s) {
        return s.charAt(0) + s.substring(1).toLowerCase();
    }
}