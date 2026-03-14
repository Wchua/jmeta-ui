package io.jmeta.ui.components.navigation;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

public class Timeline implements JMetaTemplate<Timeline.Props> {

    public enum DotVariant {DEFAULT, SUCCESS, DANGER}

    public record Event(String title, String meta, String description, DotVariant dotVariant) {
        public Event(String title, String meta, String description) {
            this(title, meta, description, DotVariant.DEFAULT);
        }
    }

    public record Props(List<Event> events) {
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<div class=\"jm-timeline\">");

        for (var event : props.events()) {
            String dotCls = switch (event.dotVariant()) {
                case SUCCESS -> "jm-timeline__dot--success";
                case DANGER -> "jm-timeline__dot--danger";
                default -> "";
            };

            ctx.html("<div class=\"jm-timeline__item\">")
                    .html("<div class=\"jm-timeline__indicator\">")
                    .html("<div").attrs().cls("jm-timeline__dot").cls(dotCls, !dotCls.isEmpty()).end().html("></div>")
                    .html("<div class=\"jm-timeline__line\"></div>")
                    .html("</div>")
                    .html("<div class=\"jm-timeline__content\">")
                    .html("<div class=\"jm-timeline__title\">").text(event.title()).html("</div>");

            if (event.meta() != null) {
                ctx.html("<div class=\"jm-timeline__meta\">").text(event.meta()).html("</div>");
            }

            if (event.description() != null) {
                ctx.html("<div class=\"jm-timeline__desc\">").text(event.description()).html("</div>");
            }

            ctx.html("</div></div>");
        }

        ctx.html("</div>");
    }
}
