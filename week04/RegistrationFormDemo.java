package week04;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Form events and simple validation; submitted values stay on this computer. */
public class RegistrationFormDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Workshop Sign-up");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
            form.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
            JTextField name = new JTextField(18), email = new JTextField(18);
            JRadioButton morning = new JRadioButton("Morning"), afternoon = new JRadioButton("Afternoon");
            ButtonGroup session = new ButtonGroup(); session.add(morning); session.add(afternoon);
            JCheckBox coding = new JCheckBox("Coding"), design = new JCheckBox("Design");
            JComboBox<String> campus = new JComboBox<>(new String[]{"Nairobi", "Kisumu", "Mombasa"});
            JTextArea notes = new JTextArea(3, 18);
            form.add(new JLabel("Name")); form.add(name);
            form.add(new JLabel("Email")); form.add(email);
            form.add(new JLabel("Session")); JPanel sessions = new JPanel(); sessions.add(morning); sessions.add(afternoon); form.add(sessions);
            form.add(new JLabel("Topics")); JPanel topics = new JPanel(); topics.add(coding); topics.add(design); form.add(topics);
            form.add(new JLabel("Campus")); form.add(campus);
            form.add(new JLabel("Notes")); form.add(new JScrollPane(notes));
            JButton submit = new JButton("Review"), clear = new JButton("Clear");
            JPanel actions = new JPanel(); actions.add(submit); actions.add(clear);
            submit.addActionListener(event -> {
                String person = name.getText().trim(), address = email.getText().trim();
                if (person.isEmpty() || !address.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
                    JOptionPane.showMessageDialog(frame, "Enter a name and a valid email address.");
                    return;
                }
                String time = morning.isSelected() ? "Morning" : afternoon.isSelected() ? "Afternoon" : "Not selected";
                JOptionPane.showMessageDialog(frame, person + " — " + time + " session at " + campus.getSelectedItem());
            });
            clear.addActionListener(event -> { name.setText(""); email.setText(""); session.clearSelection(); coding.setSelected(false); design.setSelected(false); notes.setText(""); });
            frame.add(form, BorderLayout.CENTER); frame.add(actions, BorderLayout.SOUTH);
            frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
