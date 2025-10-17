import java.awt.*;
import javax.swing.*;

public class SavingsAccountGUI extends JFrame {
    private JTextField nameField, accNumField, amountField;
    private JLabel balanceLabel;
    private double balance = 0;

    public SavingsAccountGUI() {
        // Window setup
        setTitle("Bank Account Management - Savings Account");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Header
        JLabel header = new JLabel("Savings Account Management", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 20));
        header.setOpaque(true);
        header.setBackground(new Color(102, 153, 255));
        header.setForeground(Color.WHITE);
        add(header, BorderLayout.NORTH);

        // Center panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(6, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        centerPanel.setBackground(new Color(204, 229, 255));

        // Input fields
        centerPanel.add(new JLabel("Account Holder Name:"));
        nameField = new JTextField();
        centerPanel.add(nameField);

        centerPanel.add(new JLabel("Account Number:"));
        accNumField = new JTextField();
        centerPanel.add(accNumField);

        centerPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        centerPanel.add(amountField);

        // Buttons
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton checkBalanceBtn = new JButton("Check Balance");

        centerPanel.add(depositBtn);
        centerPanel.add(withdrawBtn);
        centerPanel.add(checkBalanceBtn);

        // Balance display
        balanceLabel = new JLabel("Balance: 0.0");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        balanceLabel.setForeground(new Color(0, 102, 51));
        centerPanel.add(new JLabel()); // empty space
        centerPanel.add(balanceLabel);

        add(centerPanel, BorderLayout.CENTER);

        // Button actions
        depositBtn.addActionListener(e -> deposit());
        withdrawBtn.addActionListener(e -> withdraw());
        checkBalanceBtn.addActionListener(e -> checkBalance());

        setVisible(true);
    }

    private void deposit() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            if(amount > 0) {
                balance += amount;
                JOptionPane.showMessageDialog(this, "Deposited: " + amount);
            } else {
                JOptionPane.showMessageDialog(this, "Enter positive amount!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
        }
        amountField.setText("");
    }

    private void withdraw() {
        try {
            double amount = Double.parseDouble(amountField.getText());
            if(amount > 0) {
                if(amount <= balance) {
                    balance -= amount;
                    JOptionPane.showMessageDialog(this, "Withdrawn: " + amount);
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient balance!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Enter positive amount!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
        }
        amountField.setText("");
    }

    private void checkBalance() {
        balanceLabel.setText("Balance: " + balance);
    }

    public static void main(String[] args) {
        new SavingsAccountGUI();
    }
}
