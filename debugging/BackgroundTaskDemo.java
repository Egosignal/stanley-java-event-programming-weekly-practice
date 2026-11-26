package debugging;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

/** Uses SwingWorker for slow work so the event dispatch thread stays responsive. */
public class BackgroundTaskDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Background Task");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());
            JLabel status = new JLabel("Ready");
            JButton start = new JButton("Start work");
            start.addActionListener(event -> {
                start.setEnabled(false);
                status.setText("Working...");
                new SwingWorker<String, Void>() {
                    protected String doInBackground() throws Exception {
                        Thread.sleep(1800); // simulated slow operation runs off the EDT
                        return "Finished";
                    }
                    protected void done() {
                        try { status.setText(get()); }
                        catch (Exception error) { status.setText("Work failed"); }
                        start.setEnabled(true);
                    }
                }.execute();
            });
            frame.add(start); frame.add(status);
            frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
