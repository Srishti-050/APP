import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculatorApp extends JFrame {
    private JTextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean isOperatorClicked = false;

    public CalculatorApp() {
        setTitle("Calculator");
        setSize(350, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------------- Display ----------------
        display = new JTextField("0");
        display.setFont(new Font("Arial", Font.BOLD, 48));
        display.setHorizontalAlignment(SwingConstants.RIGHT); // number aligned right
        display.setEditable(false);
        display.setBackground(new Color(230, 230, 250));
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(display, BorderLayout.NORTH);

        // ---------------- Buttons ----------------
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.setBackground(new Color(200, 200, 255));

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "C"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 28)); // larger buttons
            btn.setBackground(text.matches("[0-9]") ? new Color(220, 220, 255) : new Color(180, 180, 255));
            btn.setFocusPainted(false);
            btn.addActionListener(new ButtonClickListener());
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // ---------------- Button Logic ----------------
    private class ButtonClickListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String command = e.getActionCommand();

            if (command.matches("[0-9]")) { // Number
                if (display.getText().equals("0") || isOperatorClicked) {
                    display.setText(command);
                    isOperatorClicked = false;
                } else {
                    display.setText(display.getText() + command);
                }
            } else if (command.equals(".")) { // Decimal
                if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
            } else if (command.matches("[\\+\\-\\*/]")) { // Operator
                try {
                    firstNumber = Double.parseDouble(display.getText());
                    operator = command;
                    isOperatorClicked = true;
                } catch (NumberFormatException ex) {
                    display.setText("0");
                }
            } else if (command.equals("=")) {
                try {
                    double secondNumber = Double.parseDouble(display.getText());
                    double result = 0;
                    switch (operator) {
                        case "+": result = firstNumber + secondNumber; break;
                        case "-": result = firstNumber - secondNumber; break;
                        case "*": result = firstNumber * secondNumber; break;
                        case "/": 
                            if (secondNumber == 0) {
                                JOptionPane.showMessageDialog(null, "Cannot divide by zero!");
                                display.setText("0");
                                return;
                            }
                            result = firstNumber / secondNumber; 
                            break;
                    }
                    // Show integer if no decimal part
                    if (result == (long) result)
                        display.setText(String.valueOf((long) result));
                    else
                        display.setText(String.valueOf(result));
                } catch (NumberFormatException ex) {
                    display.setText("0");
                }
            } else if (command.equals("C")) { // Clear
                display.setText("0");
                firstNumber = 0;
                operator = "";
                isOperatorClicked = false;
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CalculatorApp::new);
    }
}
