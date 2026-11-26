package week04;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Bounded counter controlled by buttons and keyboard shortcuts. */
public class CounterDemo {
    private int count;
    private final JLabel value = new JLabel("0", SwingConstants.CENTER);

    private void show() {
        JFrame frame = new JFrame("Counter");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(value, BorderLayout.CENTER);
        JPanel controls = new JPanel(new FlowLayout());
        JButton down = new JButton("−"), up = new JButton("+");
        down.addActionListener(event -> adjust(-1)); up.addActionListener(event -> adjust(1));
        controls.add(down); controls.add(up); frame.add(controls, BorderLayout.SOUTH);
        bind(frame, "UP", "increment", 1); bind(frame, "DOWN", "decrement", -1);
        frame.setSize(320, 220); frame.setLocationRelativeTo(null); frame.setVisible(true);
    }

    private void adjust(int step) { count = Math.max(0, Math.min(20, count + step)); value.setText(String.valueOf(count)); }

    private void bind(JFrame frame, String key, String name, int step) {
        frame.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), name);
        frame.getRootPane().getActionMap().put(name, new AbstractAction() {
            public void actionPerformed(ActionEvent event) { adjust(step); }
        });
    }

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new CounterDemo().show()); }
}
