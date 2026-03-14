package io.jmeta.ui.components.layout;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class Card implements JMetaTemplate<Card.Props> {

    public enum Style {DEFAULT, ELEVATED, FLAT, HOVER}

    public record Props(String title, String subtitle, Style cardStyle, String imageUrl) {
        public Props() {
            this(null, null, Style.DEFAULT, null);
        }

        public Props(String title) {
            this(title, null, Style.DEFAULT, null);
        }

    }

    @Override
    public void render(Props props, RenderContext ctx) {
        String styleCls = switch (props.cardStyle()) {
            case ELEVATED -> "jm-card--elevated";
            case FLAT -> "jm-card--flat";
            case HOVER -> "jm-card--hover";
            default -> "";
        };

        ctx.html("<div")
                .attrs()
                .cls("jm-card")
                .cls(styleCls, !styleCls.isEmpty())
                .end()
                .html(">");

        if (props.imageUrl() != null) {
            ctx.html("<img")
                    .attrs()
                    .cls("jm-card__image")
                    .attr("src", props.imageUrl())
                    .attr("alt", "")
                    .end()
                    .html(">");
        }

        if (props.title() != null || ctx.hasSlot("header")) {
            ctx.html("<div class=\"jm-card__header\">");
            if (ctx.hasSlot("header")) {
                ctx.slot("header");
            } else {
                ctx.html("<div>");
                ctx.html("<div class=\"jm-card__header-title\">")
                        .text(props.title())
                        .html("</div>");
                if (props.subtitle() != null) {
                    ctx.html("<div class=\"jm-card__header-subtitle\">")
                            .text(props.subtitle())
                            .html("</div>");
                }
                ctx.html("</div>");
            }
            ctx.when(ctx.hasSlot("actions"), () ->
                    ctx.html("<div class=\"jm-card__header-actions\">")
                            .slot("actions")
                            .html("</div>")
            );
            ctx.html("</div>");
        }

        ctx.html("<div class=\"jm-card__body\">");
        ctx.slot("body", ctx::slot); // default slot aliases to body
        ctx.html("</div>");

        if (ctx.hasSlot("footer")) {
            ctx.html("<div class=\"jm-card__footer\">")
                    .slot("footer")
                    .html("</div>");
        }

        ctx.html("</div>");
    }


    public static PropsBuilder propsBuilder() {
        return new PropsBuilder();
    }

    public static final class PropsBuilder {
        String title, subtitle, imageUrl;
        Style cardStyle = Style.DEFAULT;

        public PropsBuilder title(String v) {
            title = v;
            return this;
        }

        public PropsBuilder subtitle(String v) {
            subtitle = v;
            return this;
        }

        public PropsBuilder style(Style v) {
            cardStyle = v;
            return this;
        }

        public PropsBuilder image(String v) {
            imageUrl = v;
            return this;
        }

        public Props build() {
            return new Props(title, subtitle, cardStyle, imageUrl);
        }
    }

}
