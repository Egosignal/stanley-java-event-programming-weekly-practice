package week05;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** Shows common Swing controls in a small demonstration form. */
public class ComponentShowcaseDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Swing Components");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(8, 8));
            JLabel heading = new JLabel("Component Practice", SwingConstants.CENTER);
            JPanel rows = new JPanel(new GridLayout(0, 1, 4, 4));
            rows.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            JPanel user = new JPanel(new FlowLayout(FlowLayout.LEFT)); user.add(new JLabel("User:")); user.add(new JTextField(16)); rows.add(user);
            JPanel password = new JPanel(new FlowLayout(FlowLayout.LEFT)); password.add(new JLabel("Password:")); password.add(new JPasswordField(16)); rows.add(password);
            JPanel choices = new JPanel(new FlowLayout(FlowLayout.LEFT)); choices.add(new JCheckBox("Email updates")); choices.add(new JCheckBox("SMS updates")); rows.add(choices);
            JPanel options = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JRadioButton student = new JRadioButton("Student"), guest = new JRadioButton("Guest");
            ButtonGroup group = new ButtonGroup(); group.add(student); group.add(guest); options.add(student); options.add(guest); rows.add(options);
            JComboBox<String> region = new JComboBox<>(new String[]{"Coast", "Central", "Western"}); rows.add(region);
            rows.add(new JScrollPane(new JTextArea(3, 28)));
            JPanel buttons = new JPanel(); buttons.add(new JButton("Save")); buttons.add(new JButton("Cancel"));
            frame.add(heading, BorderLayout.NORTH); frame.add(rows, BorderLayout.CENTER); frame.add(buttons, BorderLayout.SOUTH);
            frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
