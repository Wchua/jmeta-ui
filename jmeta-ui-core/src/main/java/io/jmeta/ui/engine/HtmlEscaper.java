package io.jmeta.ui.engine;

/**
 * Fast, allocation-minimizing HTML escaper.
 * Handles the standard 5 characters: & < > " '
 */
public final class HtmlEscaper {

    private HtmlEscaper() {
    }

    public static String escape(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        StringBuilder sb = null;
        int start = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            String replacement = switch (c) {
                case '&' -> "&amp;";
                case '<' -> "&lt;";
                case '>' -> "&gt;";
                case '"' -> "&quot;";
                case '\'' -> "&#39;";
                default -> null;
            };

            if (replacement != null) {
                if (sb == null) sb = new StringBuilder(input.length() + 16);
                sb.append(input, start, i).append(replacement);
                start = i + 1;
            }
        }

        if (sb == null) return input;
        sb.append(input, start, input.length());
        return sb.toString();
    }
}