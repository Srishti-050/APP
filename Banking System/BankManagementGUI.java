import java.awt.*;
import javax.swing.*;

public class BankManagementGUI extends JFrame {
    // Common fields for Savings Account
    private JTextField savNameField, savAccNumField, savAmountField;
    private JLabel savBalanceLabel;
    private double savBalance = 0;

    public BankManagementGUI() {
        setTitle("Bank Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Tabbed pane
        JTabbedPane tabs = new JTabbedPane();

        // Add tabs
        tabs.add("Savings Account", createSavingsPanel());
        tabs.add("Current Account", createCurrentPanel());
        tabs.add("Fixed Deposit", createFixedDepositPanel());
        tabs.add("Recurring Deposit", createRecurringDepositPanel());

        add(tabs);
        setVisible(true);
    }

    // -------------------- Savings Account --------------------
    private JPanel createSavingsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(204, 229, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Input fields
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBackground(new Color(204, 229, 255));

        inputPanel.add(new JLabel("Account Holder Name:"));
        savNameField = new JTextField();
        inputPanel.add(savNameField);

        inputPanel.add(new JLabel("Account Number:"));
        savAccNumField = new JTextField();
        inputPanel.add(savAccNumField);

        inputPanel.add(new JLabel("Amount:"));
        savAmountField = new JTextField();
        inputPanel.add(savAmountField);

        panel.add(inputPanel, BorderLayout.CENTER);

        // Buttons and balance
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBackground(new Color(204, 229, 255));

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton checkBalanceBtn = new JButton("Check Balance");
        savBalanceLabel = new JLabel("Balance: 0.0");
        savBalanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        savBalanceLabel.setForeground(new Color(0, 102, 51));

        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(checkBalanceBtn);
        buttonPanel.add(savBalanceLabel);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        depositBtn.addActionListener(e -> depositSavings());
        withdrawBtn.addActionListener(e -> withdrawSavings());
        checkBalanceBtn.addActionListener(e -> checkSavingsBalance());

        return panel;
    }

    private void depositSavings() {
        try {
            double amount = Double.parseDouble(savAmountField.getText());
            if (amount > 0) {
                savBalance += amount;
                JOptionPane.showMessageDialog(this, "Deposited: " + amount);
            } else {
                JOptionPane.showMessageDialog(this, "Enter positive amount!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
        }
        savAmountField.setText("");
    }

    private void withdrawSavings() {
        try {
            double amount = Double.parseDouble(savAmountField.getText());
            if (amount > 0) {
                if (amount <= savBalance) {
                    savBalance -= amount;
                    JOptionPane.showMessageDialog(this, "Withdrawn: " + amount);
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient balance!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Enter positive amount!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
        }
        savAmountField.setText("");
    }

    private void checkSavingsBalance() {
        savBalanceLabel.setText("Balance: " + savBalance);
    }

    // -------------------- Current Account --------------------
    private JPanel createCurrentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 204, 229));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBackground(new Color(255, 204, 229));

        JTextField currNameField = new JTextField();
        JTextField currAccNumField = new JTextField();
        JTextField currAmountField = new JTextField();
        JLabel currBalanceLabel = new JLabel("Balance: 0.0");
        currBalanceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        currBalanceLabel.setForeground(new Color(102, 0, 51));
        double[] currBalance = {0};

        inputPanel.add(new JLabel("Account Holder Name:"));
        inputPanel.add(currNameField);
        inputPanel.add(new JLabel("Account Number:"));
        inputPanel.add(currAccNumField);
        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(currAmountField);

        panel.add(inputPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        buttonPanel.setBackground(new Color(255, 204, 229));
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton checkBalanceBtn = new JButton("Check Balance");
        buttonPanel.add(depositBtn);
        buttonPanel.add(withdrawBtn);
        buttonPanel.add(checkBalanceBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(255, 204, 229));
        bottomPanel.add(currBalanceLabel);
        panel.add(bottomPanel, BorderLayout.NORTH);

        depositBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(currAmountField.getText());
                currBalance[0] += amt;
                JOptionPane.showMessageDialog(this, "Deposited: " + amt);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!");
            }
            currAmountField.setText("");
        });

        withdrawBtn.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(currAmountField.getText());
                currBalance[0] -= amt;
                JOptionPane.showMessageDialog(this, "Withdrawn: " + amt);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!");
            }
            currAmountField.setText("");
        });

        checkBalanceBtn.addActionListener(e -> currBalanceLabel.setText("Balance: " + currBalance[0]));

        return panel;
    }

    // -------------------- Fixed Deposit --------------------
    private JPanel createFixedDepositPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(204, 255, 229));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBackground(new Color(204, 255, 229));

        JTextField fdNameField = new JTextField();
        JTextField fdAccNumField = new JTextField();
        JTextField fdPrincipalField = new JTextField();
        JTextField fdRateField = new JTextField();
        JTextField fdTenureField = new JTextField();
        JLabel fdMaturityLabel = new JLabel("Maturity Amount: 0.0");

        inputPanel.add(new JLabel("Account Holder Name:"));
        inputPanel.add(fdNameField);
        inputPanel.add(new JLabel("Account Number:"));
        inputPanel.add(fdAccNumField);
        inputPanel.add(new JLabel("Principal Amount:"));
        inputPanel.add(fdPrincipalField);
        inputPanel.add(new JLabel("Interest Rate (%):"));
        inputPanel.add(fdRateField);
        inputPanel.add(new JLabel("Tenure (years):"));
        inputPanel.add(fdTenureField);

        panel.add(inputPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        bottomPanel.setBackground(new Color(204, 255, 229));
        JButton calculateBtn = new JButton("Calculate Maturity");
        fdMaturityLabel.setFont(new Font("Arial", Font.BOLD, 16));
        fdMaturityLabel.setForeground(new Color(0, 51, 102));
        bottomPanel.add(calculateBtn);
        bottomPanel.add(fdMaturityLabel);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        calculateBtn.addActionListener(e -> {
            try {
                double principal = Double.parseDouble(fdPrincipalField.getText());
                double rate = Double.parseDouble(fdRateField.getText());
                int tenure = Integer.parseInt(fdTenureField.getText());
                double maturity = principal * Math.pow(1 + rate / 100, tenure);
                fdMaturityLabel.setText("Maturity Amount: " + String.format("%.2f", maturity));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        });

        return panel;
    }

    // -------------------- Recurring Deposit --------------------
    private JPanel createRecurringDepositPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(255, 255, 204));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        inputPanel.setBackground(new Color(255, 255, 204));

        JTextField rdNameField = new JTextField();
        JTextField rdAccNumField = new JTextField();
        JTextField rdMonthlyField = new JTextField();
        JTextField rdRateField = new JTextField();
        JTextField rdMonthsField = new JTextField();
        JLabel rdMaturityLabel = new JLabel("Maturity Amount: 0.0");

        inputPanel.add(new JLabel("Account Holder Name:"));
        inputPanel.add(rdNameField);
        inputPanel.add(new JLabel("Account Number:"));
        inputPanel.add(rdAccNumField);
        inputPanel.add(new JLabel("Monthly Deposit:"));
        inputPanel.add(rdMonthlyField);
        inputPanel.add(new JLabel("Interest Rate (%):"));
        inputPanel.add(rdRateField);
        inputPanel.add(new JLabel("Tenure (months):"));
        inputPanel.add(rdMonthsField);

        panel.add(inputPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        bottomPanel.setBackground(new Color(255, 255, 204));
        JButton calculateBtn = new JButton("Calculate Maturity");
        rdMaturityLabel.setFont(new Font("Arial", Font.BOLD, 16));
        rdMaturityLabel.setForeground(new Color(102, 51, 0));
        bottomPanel.add(calculateBtn);
        bottomPanel.add(rdMaturityLabel);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        calculateBtn.addActionListener(e -> {
            try {
                double monthly = Double.parseDouble(rdMonthlyField.getText());
                double rate = Double.parseDouble(rdRateField.getText());
                int months = Integer.parseInt(rdMonthsField.getText());
                double maturity = monthly * months + (monthly * months * rate * months / (12 * 100));
                rdMaturityLabel.setText("Maturity Amount: " + String.format("%.2f", maturity));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        });

        return panel;
    }

    public static void main(String[] args) {
        new BankManagementGUI();
    }
}
