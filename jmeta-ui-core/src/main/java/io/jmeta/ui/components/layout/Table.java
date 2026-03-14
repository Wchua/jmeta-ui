package io.jmeta.ui.components.layout;

import io.jmeta.ui.engine.JMetaTemplate;
import io.jmeta.ui.engine.RenderContext;

import java.util.List;

public class Table implements JMetaTemplate<Table.Props> {

    public record Column(String key, String label, boolean sortable) {
        public Column(String key, String label) {
            this(key, label, false);
        }
    }

    public record Props(
            List<Column> columns,
            List<List<String>> rows,   // pre-rendered cell values (HTML-safe)
            boolean striped,
            boolean hover,
            boolean compact
    ) {
        public Props(List<Column> columns, List<List<String>> rows) {
            this(columns, rows, false, true, false);
        }
    }

    @Override
    public void render(Props props, RenderContext ctx) {
        ctx.html("<div class=\"jm-table-wrap\">");
        ctx.html("<table").attrs().cls("jm-table")
                .cls("jm-table--striped", props.striped())
                .cls("jm-table--hover", props.hover()).end().html(">");

        ctx.html("<thead><tr>");
        for (var col : props.columns()) {
            ctx.html("<th>");
            ctx.text(col.label());
            if (col.sortable()) ctx.html("<button class=\"jm-table__sort-btn\" aria-label=\"Sort\">⇅</button>");
            ctx.html("</th>");
        }
        ctx.html("</tr></thead>");

        ctx.html("<tbody>");
        if (ctx.hasSlot("body")) {
            ctx.slot("body");
        } else {
            for (var row : props.rows()) {
                ctx.html("<tr>");
                for (var cell : row) {
                    ctx.html("<td>").html(cell).html("</td>"); // cells may contain HTML
                }
                ctx.html("</tr>");
            }
        }
        ctx.html("</tbody>");

        ctx.html("</table></div>");
    }
}
