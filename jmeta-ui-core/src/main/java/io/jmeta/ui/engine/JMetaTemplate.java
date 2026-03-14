package io.jmeta.ui.engine;

/**
 * Base contract for all JMeta templates.
 * <p>
 * Every template is parameterized by its own Props type, enforcing type-safety
 * at compile time — similar to JTE but with Angular-style component composition.
 * <p>
 * Usage:
 * <pre>{@code
 * public class ButtonTemplate implements JMetaTemplate<ButtonTemplate.Props> {
 *     public record Props(String label, String variant, boolean disabled) {}
 *
 *     @Override
 *     public void render(Props props, RenderContext ctx) {
 *         ctx.html("<button class=\"btn btn-" + props.variant() + "\"");
 *         if (props.disabled()) ctx.html(" disabled");
 *         ctx.html(">" + ctx.escape(props.label()) + "</button>");
 *     }
 * }
 * }</pre>
 *
 * @param <P> The strongly-typed Props record for this template
 */
public interface JMetaTemplate<P> {

    /**
     * Renders this template into the provided RenderContext.
     *
     * @param props The typed properties for this render
     * @param ctx   The render context (output + child slot support)
     */
    void render(P props, RenderContext ctx);

    /**
     * Optional: validate props before rendering. Override to add constraints.
     */
    default void validate(P props) {
    }
}