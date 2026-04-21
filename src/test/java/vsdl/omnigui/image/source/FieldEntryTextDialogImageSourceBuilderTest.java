package vsdl.omnigui.image.source;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FieldEntryTextDialogImageSourceBuilderTest {

    @Test
    void shouldThrowWhenBuiltWithNoFieldsConfigured() {
        assertThrows(IllegalArgumentException.class, () ->
                FieldEntryTextDialogImageSource.builder().build()
        );
    }

    @Test
    void shouldThrowWhenBuiltWithoutInputSizeLimits() {
        assertThrows(IllegalStateException.class, () ->
                FieldEntryTextDialogImageSource.builder()
                        .setTitle("Test Form")
                        .setTextHeight(20)
                        .setOptionCount(1)
                        .setOptionNames("Field 1")
                        .build()
        );
    }

    @Test
    void shouldThrowWhenInputSizeLimitsCountDoesNotMatchFieldCount() {
        assertThrows(IllegalArgumentException.class, () ->
                FieldEntryTextDialogImageSource.builder()
                        .setTitle("Test Form")
                        .setTextHeight(20)
                        .setOptionCount(2)
                        .setOptionNames("Field 1", "Field 2")
                        .setInputFieldCharacterLimits(10)  // only 1 limit for 2 fields
                        .build()
        );
    }
}
