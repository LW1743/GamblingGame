import java.awt.*;
import java.awt.image.BufferedImage;

public class Dice {

    public int x=100, y=100, imageNum = 0, variant = 0;
    public BufferedImage[][] image;

    Variables variables = Variables.getInstance();

    public Dice() {

    }

    public void setImage(BufferedImage[][] image) {
        this.image = image;
    }

    public void setImageNum(int imageNum, int variant) {
        this.imageNum = imageNum;
        this.variant = variant;
    }

    public void draw(Graphics2D g2) {
            g2.drawImage(image[variant][imageNum], x, y, 64, 64, null);
    }
}
