package vsdl.omnigui.image;

import org.junit.jupiter.api.Test;
import vsdl.omnigui.window.OmniPanel;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

public class ImageScalerTest {

    @Test
    public void shouldDescaleCoordinateProportionallyToSourceTargetRatio() {
        int sourceHeight = 90;
        int sourceWidth = 160;
        int targetHeight = 50;
        int targetWidth = 80;
        BufferedImage sourceImage = new BufferedImage(sourceWidth, sourceHeight, BufferedImage.TYPE_INT_RGB);
        BufferedImage targetImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
        Point scaledPoint = new Point(80, 45);
        Point sourcePoint = ImageScaler.descalePixelCoordinate(sourceImage, targetImage, scaledPoint);
        assertEquals(40, sourcePoint.x);
        assertEquals(25, sourcePoint.y);
    }

    @Test
    public void shouldReturnMouseEventCoordinates() {
        int x = 15;
        int y = 22;
        MouseEvent mouseEvent =
                new MouseEvent(new OmniPanel(false), 0, 0L, 0, x, y, 0, false);
        Point p = ImageScaler.getMouseEventCoordinates(mouseEvent);
        assertEquals(x, p.x);
        assertEquals(y, p.y);
    }

    @Test
    public void shouldScaleImageToTargetDimensions() {
        int sourceHeight = 90;
        int sourceWidth = 160;
        int targetHeight = 50;
        int targetWidth = 80;
        BufferedImage sourceImage = new BufferedImage(sourceWidth, sourceHeight, BufferedImage.TYPE_INT_RGB);
        BufferedImage targetImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
        BufferedImage destinationImage = ImageScaler.resize(sourceImage, targetImage);
        assertEquals(targetHeight, destinationImage.getHeight());
        assertEquals(targetWidth, destinationImage.getWidth());
    }
}
