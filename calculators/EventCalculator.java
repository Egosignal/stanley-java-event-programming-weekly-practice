package calculators;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** A small GUI calculator whose button action validates and processes input. */
public class EventCalculator {
    static class CalculatorEngine {
        double calculate(double first, double second, String operation) {
            if ("+".equals(operation)) return first + second;
            if ("-".equals(operation)) return first - second;
            if ("×".equals(operation)) return first * second;
            if ("÷".equals(operation)) {
                if (second == 0) throw new IllegalArgumentException("Cannot divide by zero.");
                return first / second;
            }
            throw new IllegalArgumentException("Choose an operation.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Event Calculator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new GridLayout(4, 2, 8, 8));
            JTextField first = new JTextField(), second = new JTextField();
            JComboBox<String> operation = new JComboBox<>(new String[]{"+", "-", "×", "÷"});
            JLabel result = new JLabel("Result appears here");
            JButton calculate = new JButton("Calculate");
            calculate.addActionListener(event -> {
                try {
                    double a = Double.parseDouble(first.getText().trim());
                    double b = Double.parseDouble(second.getText().trim());
                    double answer = new CalculatorEngine().calculate(a, b, (String) operation.getSelectedItem());
                    result.setText(String.format("%.4f", answer));
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(frame, "Enter numbers in both fields.");
                } catch (IllegalArgumentException error) {
                    JOptionPane.showMessageDialog(frame, error.getMessage());
                }
            });
            frame.add(new JLabel("First value")); frame.add(first);
            frame.add(new JLabel("Operation")); frame.add(operation);
            frame.add(new JLabel("Second value")); frame.add(second);
            frame.add(calculate); frame.add(result);
            frame.pack(); frame.setLocationRelativeTo(null); frame.setVisible(true);
        });
    }
}
