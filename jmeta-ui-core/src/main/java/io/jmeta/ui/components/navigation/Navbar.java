package io.jmeta.ui.components.navigation;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

public class Navbar implements JMetaTemplate<Navbar.Props> {

    public record NavLink(String href, String label, boolean active) {
        public NavLink(String href, String label) {
            this(href, label, false);
        }
    }

    public record Props(String brand, List<NavLink> links) {
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<nav class=\"jm-navbar\">")
                .html("<a class=\"jm-navbar__brand\" href=\"/\">").text(props.brand()).html("</a>")
                .html("<div class=\"jm-navbar__nav\">");

        for (var link : props.links()) {
            ctx.html("<a")
                    .attrs()
                    .cls("jm-navbar__link")
                    .cls("jm-navbar__link--active", link.active())
                    .attr("href", link.href())
                    .end()
                    .html(">").text(link.label()).html("</a>");
        }

        ctx.html("</div>");

        if (ctx.hasSlot("end")) {
            ctx.html("<div class=\"jm-navbar__end\">").slot("end").html("</div>");
        }

        ctx.html("</nav>");
    }
}
