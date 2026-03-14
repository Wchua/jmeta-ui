package io.jmeta.ui.components.navigation;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

public class Pagination implements JMetaTemplate<Pagination.Props> {

    public record Props(int currentPage, int totalPages, int siblingCount) {
        public Props(int currentPage, int totalPages) {
            this(currentPage, totalPages, 1);
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        int cur = props.currentPage();
        int total = props.totalPages();

        ctx.html("<nav class=\"jm-pagination\" aria-label=\"Pagination\">");

        // Prev
        ctx.html("<button")
                .attrs()
                .cls("jm-pagination__btn")
                .boolAttr("disabled", cur <= 1)
                .attr("aria-label", "Previous page")
                .end()
                .html(">‹</button>");

        // Pages
        for (int p = 1; p <= total; p++) {
            boolean active = p == cur;
            boolean show = p == 1
                    || p == total
                    || (p >= cur - props.siblingCount() && p <= cur + props.siblingCount());

            if (!show) {
                if (p == 2 || p == total - 1) ctx.html("<span class=\"jm-pagination__ellipsis\">…</span>");
                continue;
            }

            ctx.html("<button")
                    .attrs()
                    .cls("jm-pagination__btn")
                    .cls("jm-pagination__btn--active", active)
                    .attr("aria-current", "page", active)
                    .attr("aria-label", "Page " + p)
                    .end()
                    .html(">")
                    .text(String.valueOf(p))
                    .html("</button>");
        }

        // Next
        ctx.html("<button")
                .attrs()
                .cls("jm-pagination__btn")
                .boolAttr("disabled", cur >= total)
                .attr("aria-label", "Next page")
                .end()
                .html(">›</button>");

        ctx.html("</nav>");
    }
}
