package vsdl.omnigui.image.source;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ScrollableMenuTextDialogImageSourceBuilderTest {

    @Test
    void shouldThrowWhenBuiltWithNoOptionsConfigured() {
        assertThrows(IllegalStateException.class, () ->
                ScrollableMenuTextDialogImageSource.builder().build()
        );
    }

    @Test
    void shouldThrowWhenBuiltWithAllOptionsDisabled() {
        assertThrows(IllegalStateException.class, () ->
                ScrollableMenuTextDialogImageSource.builder()
                        .setOptionCount(1)
                        .setOptionEnabledState(false, 0)
                        .setOptionNames("Option 1")
                        .build()
        );
    }

    @Test
    void shouldThrowWhenBuiltWithoutOptionNames() {
        assertThrows(IllegalArgumentException.class, () ->
                ScrollableMenuTextDialogImageSource.builder()
                        .setOptionCount(1)
                        .build()
        );
    }

    @Test
    void shouldThrowWhenBuiltWithoutOptionExecutions() {
        assertThrows(IllegalStateException.class, () ->
                ScrollableMenuTextDialogImageSource.builder()
                        .setTitle("Test Menu")
                        .setTextHeight(20)
                        .setOptionCount(1)
                        .setOptionNames("Option 1")
                        .build()
        );
    }
}
