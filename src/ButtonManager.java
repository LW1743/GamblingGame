import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.Random;

public class ButtonManager extends JPanel implements ActionListener {

    JButton button = new JButton("Spielen");


    public ButtonManager() {
        this.add(button);
        this.setBackground(new Color(56, 130, 52));
        button.addActionListener(this);
    }

    public void runDice() {
        long lastTime = System.currentTimeMillis();
        int i = 0;
        while(i < 10) {
            Variables variables = Variables.getInstance();
            int oldVar = variables.diceVariant;
            if((System.currentTimeMillis()-lastTime) >= 150) {
                diceAnimation();
                variables.diceVariant = i+1;
                lastTime = System.currentTimeMillis();
                i++;
                MainPanel mainPanel = MainPanel.getInstance();
                mainPanel.paintComponent(mainPanel.getGraphics());
            }
            variables.diceVariant = oldVar;
        }
    }

    public void diceAnimation() {
        Random rand = new Random();
        Variables variables = Variables.getInstance();
        variables.setDice(rand.nextInt(5), rand.nextInt(5), rand.nextInt(5));
    }

    public void winEvaluator() {
        Variables variables = Variables.getInstance();
        int num = variables.getDice1()+variables.getDice2()+variables.getDice3();
        if( (num >=2) && (num <=8 ) ) {
            variables.setMoney(variables.getMoney()-50);
        }else if( (num >=9) && (num <=13 ) ) {
            variables.setMoney(variables.getMoney()+50);
        }else if( (num >=14) && (num <=15 ) ) {
            variables.setMoney(variables.getMoney()+100);
        }else if( num == 16 ) {
            variables.setMoney(variables.getMoney()+500);
        }else if( num >= 17 ) {
            variables.setMoney(variables.getMoney()+(25*50));
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == button) {
            Variables variables = Variables.getInstance();
            if(variables.getMoney() < 50) {
                int input = JOptionPane.showConfirmDialog(this, "Willst du all in gehen (riskiert Betriebssystem)", "Die Entscheidung", JOptionPane.YES_NO_OPTION);
                if(input == 0) {
                    runDice();
                    winEvaluator();
                    if(variables.getMoney() <= 0) {
                        try {
                            Runtime.getRuntime().exec("cmd /c msg * test");
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                        System.exit(0);
                    }
                }else{
                    System.exit(0);
                }
                System.out.println(input);
            }else {
                runDice();
                winEvaluator();
            }
        }
    }
}
