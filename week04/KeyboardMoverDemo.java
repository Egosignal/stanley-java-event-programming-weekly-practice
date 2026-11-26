package week04;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

/** Moves a shape with window-level arrow-key bindings. */
public class KeyboardMoverDemo extends JPanel {
    private int x = 80, y = 70;

    private KeyboardMoverDemo() {
        setBackground(Color.WHITE);
        String[] keys = {"UP", "DOWN", "LEFT", "RIGHT"};
        for (String key : keys) {
            getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke(key), key);
            getActionMap().put(key, new AbstractAction() {
                public void actionPerformed(ActionEvent event) { move(key); }
            });
        }
    }

    private void move(String direction) {
        if ("UP".equals(direction)) y -= 12;
        if ("DOWN".equals(direction)) y += 12;
        if ("LEFT".equals(direction)) x -= 12;
        if ("RIGHT".equals(direction)) x += 12;
        x = Math.max(0, Math.min(x, getWidth() - 36));
        y = Math.max(24, Math.min(y, getHeight() - 36));
        repaint();
    }

    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        graphics.setColor(Color.BLUE);
        graphics.fillOval(x, y, 36, 36);
        graphics.setColor(Color.BLACK);
        graphics.drawString("Use arrow keys", 12, 18);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Keyboard Mover");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new KeyboardMoverDemo());
            frame.setSize(480, 360); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
