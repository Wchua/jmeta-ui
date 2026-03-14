package io.jmeta.ui.theme;

import io.jmeta.ui.theme.css.*;

/**
 * JMeta UI design token system.
 * Generates CSS custom properties consumed by all components.
 * Supports light/dark themes and custom overrides.
 */
public final class Theme {

    public enum Mode {LIGHT, DARK}

    private final Mode mode;
    private final String primaryHue;   // e.g. "221"
    private final String accentHue;    // e.g. "262"
    private final String radius;       // e.g. "0.5rem"
    private final String fontSans;
    private final String fontMono;

    Theme(ThemeBuilder b) {
        this.mode = b.mode;
        this.primaryHue = b.primaryHue;
        this.accentHue = b.accentHue;
        this.radius = b.radius;
        this.fontSans = b.fontSans;
        this.fontMono = b.fontMono;
    }

    /**
     * Default light theme.
     */
    public static Theme light() {
        return builder().build();
    }

    /**
     * Default dark theme.
     */
    public static Theme dark() {
        return builder().mode(Mode.DARK).build();
    }

    public static ThemeBuilder builder() {
        return new ThemeBuilder();
    }

    /**
     * Emit the full CSS for this theme: variables + base styles + component styles.
     */
    public String css() {
        boolean dark = mode == Mode.DARK;
        return """
                @import url('https://fonts.googleapis.com/css2?family=DM+Sans:wght@300;400;500;600&family=DM+Mono:wght@400;500&family=DM+Serif+Display&display=swap');
                
                :root {
                  /* ── Color palette ── */
                  --jm-primary-hue: %s;
                  --jm-accent-hue: %s;
                
                  --jm-primary-50:  hsl(%s, 95%%, 97%%);
                  --jm-primary-100: hsl(%s, 90%%, 93%%);
                  --jm-primary-200: hsl(%s, 85%%, 85%%);
                  --jm-primary-300: hsl(%s, 80%%, 74%%);
                  --jm-primary-400: hsl(%s, 75%%, 60%%);
                  --jm-primary-500: hsl(%s, 72%%, 50%%);
                  --jm-primary-600: hsl(%s, 72%%, 42%%);
                  --jm-primary-700: hsl(%s, 68%%, 34%%);
                  --jm-primary-800: hsl(%s, 60%%, 26%%);
                  --jm-primary-900: hsl(%s, 52%%, 18%%);
                
                  --jm-accent-500: hsl(%s, 60%%, 52%%);
                  --jm-accent-600: hsl(%s, 60%%, 44%%);
                
                  /* ── Semantic ── */
                  --jm-success-bg:   hsl(142, 76%%, 94%%);
                  --jm-success-text: hsl(142, 72%%, 26%%);
                  --jm-success-border: hsl(142, 60%%, 70%%);
                
                  --jm-warning-bg:   hsl(38, 92%%, 93%%);
                  --jm-warning-text: hsl(32, 90%%, 28%%);
                  --jm-warning-border: hsl(38, 80%%, 68%%);
                
                  --jm-danger-bg:    hsl(0, 88%%, 95%%);
                  --jm-danger-text:  hsl(0, 72%%, 36%%);
                  --jm-danger-border: hsl(0, 72%%, 74%%);
                
                  --jm-info-bg:      hsl(200, 85%%, 94%%);
                  --jm-info-text:    hsl(200, 78%%, 28%%);
                  --jm-info-border:  hsl(200, 72%%, 66%%);
                
                  /* ── Surface ── */
                  --jm-bg:          %s;
                  --jm-bg-raised:   %s;
                  --jm-bg-sunken:   %s;
                  --jm-border:      %s;
                  --jm-border-strong: %s;
                
                  /* ── Text ── */
                  --jm-text:        %s;
                  --jm-text-muted:  %s;
                  --jm-text-subtle: %s;
                  --jm-text-inverse: %s;
                
                  /* ── Spacing ── */
                  --jm-space-1: 0.25rem;
                  --jm-space-2: 0.5rem;
                  --jm-space-3: 0.75rem;
                  --jm-space-4: 1rem;
                  --jm-space-5: 1.25rem;
                  --jm-space-6: 1.5rem;
                  --jm-space-8: 2rem;
                  --jm-space-10: 2.5rem;
                  --jm-space-12: 3rem;
                
                  /* ── Typography ── */
                  --jm-font-sans: '%s', system-ui, sans-serif;
                  --jm-font-mono: '%s', monospace;
                  --jm-font-display: 'DM Serif Display', serif;
                
                  /* ── Shape ── */
                  --jm-radius-sm:  calc(%s * 0.5);
                  --jm-radius:     %s;
                  --jm-radius-md:  calc(%s * 1.5);
                  --jm-radius-lg:  calc(%s * 2.5);
                  --jm-radius-full: 9999px;
                
                  /* ── Shadows ── */
                  --jm-shadow-sm:  0 1px 2px rgba(0,0,0,0.06), 0 1px 3px rgba(0,0,0,0.08);
                  --jm-shadow:     0 2px 8px rgba(0,0,0,0.08), 0 4px 16px rgba(0,0,0,0.06);
                  --jm-shadow-md:  0 4px 16px rgba(0,0,0,0.10), 0 8px 32px rgba(0,0,0,0.08);
                  --jm-shadow-lg:  0 8px 32px rgba(0,0,0,0.12), 0 16px 48px rgba(0,0,0,0.10);
                
                  /* ── Transitions ── */
                  --jm-duration-fast:   120ms;
                  --jm-duration:        200ms;
                  --jm-duration-slow:   350ms;
                  --jm-ease:            cubic-bezier(0.4, 0, 0.2, 1);
                  --jm-ease-spring:     cubic-bezier(0.34, 1.56, 0.64, 1);
                
                  /* ── Z-index ── */
                  --jm-z-dropdown:  1000;
                  --jm-z-sticky:    1100;
                  --jm-z-overlay:   1200;
                  --jm-z-modal:     1300;
                  --jm-z-toast:     1400;
                  --jm-z-tooltip:   1500;
                }
                
                *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
                
                body {
                  font-family: var(--jm-font-sans);
                  font-size: 0.9375rem;
                  line-height: 1.6;
                  color: var(--jm-text);
                  background: var(--jm-bg);
                  -webkit-font-smoothing: antialiased;
                }
                
                %s
                """.formatted(
                primaryHue, accentHue,
                // Primary scale (12x hue)
                primaryHue, primaryHue, primaryHue, primaryHue, primaryHue, primaryHue,
                primaryHue, primaryHue, primaryHue, primaryHue,
                // Accent
                accentHue, accentHue,
                // Surfaces
                dark ? "hsl(224,14%,10%)" : "hsl(0,0%,99%)",
                dark ? "hsl(224,12%,14%)" : "#ffffff",
                dark ? "hsl(224,16%,8%)" : "hsl(220,20%,97%)",
                dark ? "hsl(224,14%,22%)" : "hsl(220,13%,91%)",
                dark ? "hsl(224,14%,30%)" : "hsl(220,13%,82%)",
                // Text
                dark ? "hsl(220,14%,93%)" : "hsl(224,22%,12%)",
                dark ? "hsl(220,10%,62%)" : "hsl(224,12%,42%)",
                dark ? "hsl(220,8%,44%)" : "hsl(224,8%,62%)",
                dark ? "hsl(224,22%,12%)" : "hsl(220,14%,93%)",
                // Typography
                fontSans, fontMono,
                // Radius (4x)
                radius, radius, radius, radius,
                componentCss()
        );
    }

    /**
     * All component CSS bundled together.
     */
    private String componentCss() {
        return ButtonCss.CSS +
                BadgeCss.CSS +
                InputCss.CSS +
                CardCss.CSS +
                TableCss.CSS +
                AlertCss.CSS +
                TagCss.CSS +
                ChipCss.CSS +
                AvatarCss.CSS +
                ProgressCss.CSS +
                SpinnerCss.CSS +
                TooltipCss.CSS +
                DividerCss.CSS +
                PaginationCss.CSS +
                BreadcrumbCss.CSS +
                NavbarCss.CSS +
                SidebarCss.CSS +
                ModalCss.CSS +
                AccordionCss.CSS +
                TabsCss.CSS +
                TimelineCss.CSS +
                StatCardCss.CSS;
    }

}