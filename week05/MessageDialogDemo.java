package week05;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** Displays informational, warning, and confirmation dialogs. */
public class MessageDialogDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(null, "Welcome to the Swing examples.", "Welcome", JOptionPane.INFORMATION_MESSAGE);
            int choice = JOptionPane.showConfirmDialog(null, "Open a second message?", "Continue", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) JOptionPane.showMessageDialog(null, "Dialog accepted.", "Result", JOptionPane.PLAIN_MESSAGE);
        });
    }
}
