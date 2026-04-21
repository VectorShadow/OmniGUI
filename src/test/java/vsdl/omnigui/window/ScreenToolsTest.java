package vsdl.omnigui.window;

import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.*;

public class ScreenToolsTest {

    @Test
    public void shouldReturnDefaultWindowDimensionsScaledFromMonitor() {
        Dimension monitorDim = ScreenTools.getMonitorDimension();
        Dimension defaultWindowDim = ScreenTools.getDefaultWindowSize();
        assertEquals((int)(monitorDim.height / Math.sqrt(2.0)), defaultWindowDim.height);
        assertEquals((int)(monitorDim.width / Math.sqrt(2.0)), defaultWindowDim.width);
    }

    @Test
    public void shouldReturnOriginThatCentersWindowOnMonitor() {
        Dimension monitorDim = ScreenTools.getMonitorDimension();
        Dimension defaultWindowDim = ScreenTools.getDefaultWindowSize();
        Point frameOrigin = ScreenTools.centeredOrigin(defaultWindowDim);
        assertEquals((int)(monitorDim.getWidth() - defaultWindowDim.getWidth()) / 2, frameOrigin.x);
        assertEquals((int)(monitorDim.getHeight() - defaultWindowDim.getHeight()) / 2, frameOrigin.y);
    }
}
