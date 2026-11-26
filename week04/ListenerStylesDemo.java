package week04;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Compares a named listener, anonymous listener, lambda, and method reference. */
public class ListenerStylesDemo {
    private static void report(ActionEvent event) { System.out.println("Method reference handled " + event.getActionCommand()); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Listener Styles");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(4, 1, 6, 6));
            JButton named = new JButton("Named listener");
            named.addActionListener(new NamedListener());
            JButton anonymous = new JButton("Anonymous listener");
            anonymous.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent event) { System.out.println("Anonymous class handled the click."); }
            });
            JButton lambda = new JButton("Lambda");
            lambda.addActionListener(event -> System.out.println("Lambda handled the click."));
            JButton reference = new JButton("Method reference");
            reference.addActionListener(ListenerStylesDemo::report);
            frame.add(named); frame.add(anonymous); frame.add(lambda); frame.add(reference);
            frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }

    private static class NamedListener implements ActionListener {
        public void actionPerformed(ActionEvent event) { System.out.println("Named class handled the click."); }
    }
}
