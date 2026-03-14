package io.jmeta.ui.theme;

public final class ThemeBuilder {
    Theme.Mode mode = Theme.Mode.LIGHT;
    String primaryHue = "221";
    String accentHue = "262";
    String radius = "0.5rem";
    String fontSans = "DM Sans";
    String fontMono = "DM Mono";

    public ThemeBuilder mode(Theme.Mode m) {
        this.mode = m;
        return this;
    }

    public ThemeBuilder primaryHue(String h) {
        this.primaryHue = h;
        return this;
    }

    public ThemeBuilder accentHue(String h) {
        this.accentHue = h;
        return this;
    }

    public ThemeBuilder radius(String r) {
        this.radius = r;
        return this;
    }

    public ThemeBuilder fontSans(String f) {
        this.fontSans = f;
        return this;
    }

    public ThemeBuilder fontMono(String f) {
        this.fontMono = f;
        return this;
    }

    public Theme build() {
        return new Theme(this);
    }

}
