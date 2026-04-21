package vsdl.omnigui.image;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import vsdl.omnigui.image.source.TextImageSourceConfiguration;

import java.awt.*;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

public class TextImagerTest {

    @AfterEach
    void resetGlobalFont() {
        TextImager.resetFontName();
        TextImager.resetFontStyle();
    }

    @Test
    void shouldProduceCorrectDimensionsWhenUsingDefaultFont() {
        int width = 200;
        int height = 20;
        TextImageSourceConfiguration config = new TextImageSourceConfiguration(
                height, width, Color.WHITE, Color.BLACK
        );

        BufferedImage result = TextImager.image("Hello world", config);

        assertNotNull(result);
        assertEquals(width, result.getWidth());
        assertEquals(height, result.getHeight());
    }

    @Test
    void shouldProduceCorrectDimensionsWhenFontOverrideIsSet() {
        int width = 200;
        int height = 20;
        // Override with a specific font name and bold style
        TextImageSourceConfiguration config = new TextImageSourceConfiguration(
                height, width, Color.WHITE, Color.BLACK, Font.MONOSPACED, Font.BOLD
        );

        assertTrue(config.getFontName().isPresent(), "fontName override should be present");
        assertTrue(config.getFontStyle().isPresent(), "fontStyle override should be present");
        assertEquals(Font.MONOSPACED, config.getFontName().get());
        assertEquals(Font.BOLD, config.getFontStyle().get());

        BufferedImage result = TextImager.image("Hello world", config);

        assertNotNull(result);
        assertEquals(width, result.getWidth());
        assertEquals(height, result.getHeight());
    }

    @Test
    void shouldReturnEmptyOptionalsWhenNoFontOverrideIsSet() {
        TextImageSourceConfiguration config = new TextImageSourceConfiguration(
                20, 200, Color.WHITE, Color.BLACK
        );

        assertTrue(config.getFontName().isEmpty(), "fontName should be absent when not overridden");
        assertTrue(config.getFontStyle().isEmpty(), "fontStyle should be absent when not overridden");
    }

    @Test
    void shouldRenderSuccessfullyWhenGlobalFontIsSetAndNoConfigOverride() {
        TextImager.setFontName(Font.MONOSPACED);
        TextImager.setFontStyle(Font.BOLD);

        TextImageSourceConfiguration config = new TextImageSourceConfiguration(
                20, 200, Color.WHITE, Color.BLACK
        );

        // Global override is active, config has no font override — should still render without error
        BufferedImage result = TextImager.image("Test", config);
        assertNotNull(result);
    }

    @Test
    void shouldRenderSuccessfullyAndHoldOverrideValuesWhenBothGlobalAndConfigFontAreSet() {
        TextImager.setFontName(Font.SERIF);
        TextImager.setFontStyle(Font.ITALIC);

        TextImageSourceConfiguration config = new TextImageSourceConfiguration(
                20, 200, Color.WHITE, Color.BLACK, Font.MONOSPACED, Font.BOLD
        );

        // Verifies rendering completes without error and config holds the expected override values.
        // Pixel-level verification that the override font was used is not practical in a unit test.
        BufferedImage result = TextImager.image("Override", config);
        assertNotNull(result);
        assertEquals(Font.MONOSPACED, config.getFontName().get());
        assertEquals(Font.BOLD, config.getFontStyle().get());
    }
}
