package week04;

import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** Watches a text document and updates a live character count. */
public class CharacterCounterDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Live Character Count");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JTextArea text = new JTextArea(7, 36);
            JLabel count = new JLabel("0 / 200 characters", SwingConstants.CENTER);
            Runnable refresh = () -> {
                int length = text.getText().length();
                count.setText(length + " / 200 characters");
                count.setForeground(length > 200 ? Color.RED : Color.DARK_GRAY);
            };
            text.getDocument().addDocumentListener(new DocumentListener() {
                public void insertUpdate(DocumentEvent event) { refresh.run(); }
                public void removeUpdate(DocumentEvent event) { refresh.run(); }
                public void changedUpdate(DocumentEvent event) { refresh.run(); }
            });
            frame.add(new JScrollPane(text), BorderLayout.CENTER);
            frame.add(count, BorderLayout.SOUTH);
            frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
