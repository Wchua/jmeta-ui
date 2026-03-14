package io.jmeta.ui.engine;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HtmlEscaperTest {

    @Test
    void testEscape() {
        assertEquals("&lt;div&gt;", HtmlEscaper.escape("<div>"));
        assertEquals("Hello &amp; World", HtmlEscaper.escape("Hello & World"));
        assertEquals("5 &gt; 3", HtmlEscaper.escape("5 > 3"));
        assertEquals("5 &lt; 3", HtmlEscaper.escape("5 < 3"));
        assertEquals("She said &quot;Hello&quot;", HtmlEscaper.escape("She said \"Hello\""));
        assertEquals("Use &#39;single quotes&#39;", HtmlEscaper.escape("Use 'single quotes'"));
    }

}