import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.image.BufferedImage;
import java.io.File;

public class MainPanel extends JPanel implements Runnable, ComponentListener {

    Thread mainThread;
    BufferedImage background, dices;
    BufferedImage[][] dice = new BufferedImage[15][6];
    static MainPanel mainPanel;

    long delta=10, lastTime = 0;
    Dice dice1 = new Dice();
    Dice dice2 = new Dice();
    Dice dice3 = new Dice();


    public MainPanel() {
        setup();
    }

    public static MainPanel getInstance() {
        if(mainPanel == null) {
            mainPanel = new MainPanel();
        }
        return mainPanel;
    }

    public void startMainThread() {
        mainThread = new Thread(this);
        mainThread.start();
    }

    public void setup() {
        this.setBackground(new Color(56, 130, 52));
        this.addComponentListener(this);
        startMainThread();
        loadImages();
        setDiceLocation();
        dice1.setImage(dice);
        dice2.setImage(dice);
        dice3.setImage(dice);
    }

    public void setDiceLocation() {
        dice1.x = (super.getWidth()/5)-32;
        dice1.y = super.getHeight()/2;
        dice2.x = (super.getWidth()/2)-32;
        dice2.y = super.getHeight()/2;
        dice3.x = ((super.getWidth()/5)*4)-32;
        dice3.y = super.getHeight()/2;
    }

    public void update() {
        Variables variables = Variables.getInstance();
        dice1.setImageNum(variables.dice1, variables.diceVariant);
        dice2.setImageNum(variables.dice2, variables.diceVariant);
        dice3.setImageNum(variables.dice3, variables.diceVariant);
    }

    public void loadImages() {
        try{
            background = ImageIO.read(new File("assets/BackgroundTexture.png"));
            dices = ImageIO.read(new File("assets/dice.png"));

        }catch(Exception e){
            System.out.println("Error loading background image");
        }
        for(int column = 0; column < 15; column++) {
            for(int row = 0; row < 6; row++) {
                dice[column][row] = dices.getSubimage((row*16),column*16, 16, 16 );
            }
        }
    }


    @Override
    public void run() {

        while(mainThread.isAlive()){

            update();
            repaint();
        }

    }

    public void drawMoneyCounter(Graphics2D g2) {
        Variables variables = Variables.getInstance();
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        g2.drawString(variables.getMoney() + "$", 20, 20);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.black);
        drawMoneyCounter(g2);
        dice1.draw(g2);
        dice2.draw(g2);
        dice3.draw(g2);
        g2.dispose();
    }

    public void repaint() {
        super.repaint();
    }


    @Override
    public void componentResized(ComponentEvent e) {
        if(e.getComponent() == this) {
            setDiceLocation();
        }
    }

    @Override
    public void componentMoved(ComponentEvent e) {

    }

    @Override
    public void componentShown(ComponentEvent e) {

    }

    @Override
    public void componentHidden(ComponentEvent e) {

    }
}
