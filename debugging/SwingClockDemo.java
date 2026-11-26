package debugging;

import java.awt.FlowLayout;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.Timer;
import javax.swing.SwingUtilities;

/** Swing Timer updates the label on the EDT and supports clean start/stop. */
public class SwingClockDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Clock");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());
            JLabel clock = new JLabel("Stopped");
            JButton toggle = new JButton("Start");
            DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss");
            Timer timer = new Timer(1000, event -> clock.setText(LocalTime.now().format(format)));
            toggle.addActionListener(event -> {
                if (timer.isRunning()) { timer.stop(); toggle.setText("Start"); }
                else { timer.start(); toggle.setText("Stop"); }
            });
            frame.add(clock); frame.add(toggle);
            frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
