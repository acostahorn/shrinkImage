import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class utils {
    public static Image shrinkImage(String pathName, int width, int height) {
        try {
            BufferedImage bufferedImage = ImageIO.read(new File(pathName));
            Image image = bufferedImage.getScaledInstance (width, height, Image.SCALE_DEFAULT);
            return image;
        } catch (java.io.IOException e) {
            System.out.println("Error: " + e);
            return null;
        }
    }

}
