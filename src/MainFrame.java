import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {


    private JPanel mainPanel;
    private JPanel containerPanel;
    private JPanel buttonPanel;

    public MainFrame() {
        setSize(new Dimension(800, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setContentPane(containerPanel);
        setVisible(true);
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
        mainPanel = MainPanel.getInstance();
        buttonPanel = new ButtonManager();

    }
}
