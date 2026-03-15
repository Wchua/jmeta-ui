package io.jmeta.ui.showcase;

import io.jmeta.ui.components.form.*;
import io.jmeta.ui.components.layout.*;
import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;
import io.jmeta.ui.engine.Slots;

import java.util.List;

public final class FormSection implements JMetaTemplate<FormSection.Props> {

    public record Props() {
    }

    private final Input input = new Input();
    private final Select select = new Select();
    private final Card card = new Card();

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<section class=\"sc-section\" id=\"forms\">");

        ctx.html("<div class=\"sc-section__header\">")
                .html("<h2 class=\"sc-section__title\">Form Controls</h2>")
                .html("<p class=\"sc-section__desc\">")
                .html("Input, Select, Checkbox, Radio and Switch — all rendered via ")
                .html("<code>Input</code> and <code>Select</code> with full ")
                .html("label, hint, error and icon support.")
                .html("</p></div>");

        ctx.html("<div class=\"sc-grid sc-grid--2\">");

        // Text inputs
        ctx.render(card, Card.propsBuilder().title("Input — default & icon").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div class=\"sc-demo__body--col\" style=\"display:flex;flex-direction:column;gap:1rem\">");
                    ctx.render(input, Input.propsBuilder()
                            .id("name").label("Full Name")
                            .placeholder("Jane Appleseed")
                            .hint("Your legal full name")
                            .build()
                    );
                    ctx.render(input, Input.propsBuilder()
                            .id("email").label("Email").type("email")
                            .placeholder("you@example.com")
                            .prefixIcon("✉").required()
                            .build()
                    );
                    ctx.render(input, Input.propsBuilder()
                            .id("pwd").label("Password").type("password")
                            .value("weak")
                            .error("Password must be at least 8 characters")
                            .build()
                    );
                    ctx.html("</div>");
                }).build()
        );

        // Select
        ctx.render(card, Card.propsBuilder().title("Select").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div style=\"display:flex;flex-direction:column;gap:1rem\">");
                    ctx.render(select, Select.propsBuilder()
                            .id("country").label("Country")
                            .placeholder("Choose a country…")
                            .options(List.of(
                                    new Select.Option("us", "United States"),
                                    new Select.Option("uk", "United Kingdom"),
                                    new Select.Option("ca", "Canada"),
                                    new Select.Option("au", "Australia")
                            ))
                            .build()
                    );
                    ctx.render(select, Select.propsBuilder()
                            .id("fw").label("Framework").value("jmeta")
                            .groups(List.of(
                                    new Select.OptionGroup("JVM", List.of(
                                            new Select.Option("spring", "Spring"),
                                            new Select.Option("jmeta", "jmeta"),
                                            new Select.Option("quarkus", "Quarkus")
                                    )),
                                    new Select.OptionGroup("JavaScript", List.of(
                                            new Select.Option("next", "Next.js"),
                                            new Select.Option("nuxt", "Nuxt")
                                    ))
                            ))
                            .build()
                    );
                    ctx.html("</div>");
                }).build()
        );

        // Checkbox & Radio
        ctx.render(card, Card.propsBuilder().title("Checkbox & Radio").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div style=\"display:grid;grid-template-columns:1fr 1fr;gap:1.5rem\">");

                    ctx.html("<div style=\"display:flex;flex-direction:column;gap:.75rem\">");
                    checkboxRow(ctx, "Notifications enabled", true, false);
                    checkboxRow(ctx, "Marketing emails", false, false);
                    checkboxRow(ctx, "Disabled option", false, true);
                    ctx.html("</div>");

                    ctx.html("<div style=\"display:flex;flex-direction:column;gap:.75rem\">");
                    radioRow(ctx, "plan", "Free plan", "free", true);
                    radioRow(ctx, "plan", "Pro — $12/mo", "pro", false);
                    radioRow(ctx, "plan", "Enterprise", "ent", false);
                    ctx.html("</div>");

                    ctx.html("</div>");
                }).build()
        );

        // Switch
        ctx.render(card, Card.propsBuilder().title("Switch").build(),
                Slots.builder().slot("body", () -> {
                    ctx.html("<div style=\"display:flex;flex-direction:column;gap:.875rem\">");
                    switchRow(ctx, "Dark mode", true);
                    switchRow(ctx, "Notifications", false);
                    switchRow(ctx, "Auto-save", true);
                    switchRow(ctx, "Beta features", false);
                    ctx.html("</div>");
                }).build()
        );

        ctx.html("</div></section>");
    }

    private void checkboxRow(RenderContext ctx, String label, boolean checked, boolean disabled) {
        ctx.html("<label class=\"jm-checkbox-wrap\"" + (disabled ? " style=\"opacity:.5\"" : "") + ">")
                .html("<input type=\"checkbox\" class=\"jm-checkbox\"")
                .when(checked, () -> ctx.html(" checked"))
                .when(disabled, () -> ctx.html(" disabled"))
                .html(">")
                .html("<span>").text(label).html("</span>")
                .html("</label>");
    }

    private void radioRow(RenderContext ctx, String name, String label, String value, boolean checked) {
        ctx.html("<label class=\"jm-radio-wrap\">")
                .html("<input type=\"radio\" class=\"jm-radio\"")
                .html(" name=\"").text(name).html("\"")
                .html(" value=\"").text(value).html("\"")
                .when(checked, () -> ctx.html(" checked"))
                .html(">")
                .html("<span>").text(label).html("</span>")
                .html("</label>");
    }

    private void switchRow(RenderContext ctx, String label, boolean on) {
        ctx.html("<label class=\"jm-switch-wrap\">")
                .html("<div")
                .attrs().cls("jm-switch").cls("jm-switch--on", on).end()
                .html("></div>")
                .html("<span>").text(label).html("</span>")
                .html("</label>");
    }
}