import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.Color;

public class HeatmapImageWriter {
    public static void writeArrayAsImage(int[][] array, String outputFilePath) throws IOException {
        int height = array.length;
        int width = array[0].length;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int value = array[y][x];
                Color color;

                switch (value) {
                    case 0:
                        color = Color.WHITE;
                        break;
                    case 1:
                        color = Color.YELLOW;
                        break;
                    case 2:
                        color = new Color(150, 75, 0);
                        break;
                    case 3:
                        color = Color.RED;
                        break;
                    default:
                        color = Color.BLUE;
                        break;
                }

                image.setRGB(x, y, color.getRGB());
            }
        }
        File outputFile = new File(outputFilePath);
        ImageIO.write(image, "png", outputFile);
    }
}

