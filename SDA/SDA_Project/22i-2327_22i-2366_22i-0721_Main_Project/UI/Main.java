package UI;

import inventory.ui.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Create and display the main frame
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);  // Make sure the frame is visible
            mainFrame.setExtendedState(MainFrame.MAXIMIZED_BOTH);  // Maximizing the window
        });

        System.out.println(UI.db.DBHandler.getInstance().getConnection());  // Just for testing DB connection, you can remove if unnecessary
    }
}
