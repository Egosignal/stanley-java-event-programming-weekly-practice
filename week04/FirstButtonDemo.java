package week04;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/** First Swing event: a click listener opens a local message dialog. */
public class FirstButtonDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("First Button");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());
            JButton button = new JButton("Show message");
            button.addActionListener(event -> JOptionPane.showMessageDialog(frame, "The action listener ran."));
            frame.add(button);
            frame.setSize(320, 150);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
