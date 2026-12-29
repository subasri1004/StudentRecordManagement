
import gui.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());

        } catch (Exception e) {

            System.out.println(
                    "Unable to set system appearance.");
        }

        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
}
