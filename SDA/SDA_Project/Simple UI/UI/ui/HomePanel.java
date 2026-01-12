package inventory.ui;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {
    public HomePanel(String userRole) {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);

        JLabel welcome = new JLabel("Welcome, " + userRole + "!");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcome.setForeground(StyleConstants.PRIMARY_COLOR);
        
        add(welcome);
    }
}
