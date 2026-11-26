package week05;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Minimal Swing window created on the event dispatch thread. */
public class WindowDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Window Basics");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new JLabel("Window ready", SwingConstants.CENTER), BorderLayout.CENTER);
            frame.setSize(420, 260); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
