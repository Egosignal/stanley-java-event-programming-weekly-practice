package debugging;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/** A working listener changes the label every time the event source is clicked. */
public class ListenerWiringDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Listener Wiring");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());
            JLabel value = new JLabel("Clicks: 0");
            JButton increment = new JButton("Add one");
            int[] clicks = {0};
            increment.addActionListener(event -> value.setText("Clicks: " + (++clicks[0])));
            frame.add(increment); frame.add(value);
            frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
