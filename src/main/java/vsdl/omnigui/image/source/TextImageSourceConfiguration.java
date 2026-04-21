package vsdl.omnigui.image.source;

import java.awt.*;
import java.util.Optional;

public class TextImageSourceConfiguration {

    private final int lineHeight;
    private final Dimension textAreaDimension;
    private final Color textBackgroundColor;
    private final Color textForegroundColor;
    private final String fontName;   // null = use TextImager global default
    private final Integer fontStyle; // null = use TextImager global default

    public TextImageSourceConfiguration(int lineHeight, int width, Color textBackgroundColor, Color textForegroundColor) {
        this(lineHeight, new Dimension(width, lineHeight), textBackgroundColor, textForegroundColor, null, null);
    }

    public TextImageSourceConfiguration(int lineHeight, Dimension textAreaDimension, Color textBackgroundColor, Color textForegroundColor) {
        this(lineHeight, textAreaDimension, textBackgroundColor, textForegroundColor, null, null);
    }

    public TextImageSourceConfiguration(int lineHeight, int width, Color textBackgroundColor, Color textForegroundColor, String fontName, int fontStyle) {
        this(lineHeight, new Dimension(width, lineHeight), textBackgroundColor, textForegroundColor, fontName, fontStyle);
    }

    public TextImageSourceConfiguration(int lineHeight, Dimension textAreaDimension, Color textBackgroundColor, Color textForegroundColor, String fontName, Integer fontStyle) {
        this.lineHeight = lineHeight;
        this.textAreaDimension = textAreaDimension;
        this.textBackgroundColor = textBackgroundColor;
        this.textForegroundColor = textForegroundColor;
        this.fontName = fontName;
        this.fontStyle = fontStyle;
    }

    public int getLineHeight() {
        return lineHeight;
    }

    public Dimension getTextAreaDimension() {
        return textAreaDimension;
    }

    public Color getTextBackgroundColor() {
        return textBackgroundColor;
    }

    public Color getTextForegroundColor() {
        return textForegroundColor;
    }

    /** Returns the font name override, or empty to use {@link vsdl.omnigui.image.TextImager}'s global default. */
    public Optional<String> getFontName() {
        return Optional.ofNullable(fontName);
    }

    /** Returns the font style override, or empty to use {@link vsdl.omnigui.image.TextImager}'s global default. */
    public Optional<Integer> getFontStyle() {
        return Optional.ofNullable(fontStyle);
    }

    public TextImageSourceConfiguration clone() {
        return new TextImageSourceConfiguration(lineHeight, textAreaDimension, textBackgroundColor, textForegroundColor, fontName, fontStyle);
    }
}
