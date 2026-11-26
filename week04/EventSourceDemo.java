package week04;

import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** One listener reads the action command to identify the event source. */
public class EventSourceDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Event Source");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(4, 1, 4, 4));
            JLabel result = new JLabel("Choose an action", SwingConstants.CENTER);
            ActionListener shared = event -> result.setText("Selected: " + event.getActionCommand());
            for (String command : new String[]{"Add", "Remove", "Reset"}) {
                JButton button = new JButton(command);
                button.setActionCommand(command.toUpperCase());
                button.addActionListener(shared);
                frame.add(button);
            }
            frame.add(result);
            frame.setSize(360, 250); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
