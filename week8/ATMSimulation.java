import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ATMSimulation extends JFrame implements ActionListener {

    // Components for PIN login
    JLabel pinLabel;
    JPasswordField pinField;
    JButton loginButton;

    // Components for ATM operations
    JButton checkBalanceBtn, depositBtn, withdrawBtn;
    double balance = 10000; // initial balance
    final String correctPIN = "1234"; // preset PIN

    ATMSimulation() {
        setTitle("ATM Simulation");
        setLayout(new FlowLayout());

        // PIN section
        pinLabel = new JLabel("Enter PIN:");
        pinField = new JPasswordField(10);
        loginButton = new JButton("Login");
        loginButton.addActionListener(this);

        // Add PIN components to frame
        add(pinLabel);
        add(pinField);
        add(loginButton);

        // Frame setup
        setSize(300, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        // Check if login button clicked
        if (e.getSource() == loginButton) {
            String enteredPIN = new String(pinField.getPassword());
            if (enteredPIN.equals(correctPIN)) {
                showATMOptions();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid PIN! Try again.");
            }
        }
        // Check balance
        else if (e.getSource() == checkBalanceBtn) {
            JOptionPane.showMessageDialog(this, "Current Balance: ₹" + balance);
        }
        // Deposit money
        else if (e.getSource() == depositBtn) {
            String amountStr = JOptionPane.showInputDialog(this, "Enter amount to deposit:");
            try {
                double amount = Double.parseDouble(amountStr);
                balance += amount;
                JOptionPane.showMessageDialog(this, "₹" + amount + " deposited successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!");
            }
        }
        // Withdraw money
        else if (e.getSource() == withdrawBtn) {
            String amountStr = JOptionPane.showInputDialog(this, "Enter amount to withdraw:");
            try {
                double amount = Double.parseDouble(amountStr);
                if (amount <= balance) {
                    balance -= amount;
                    JOptionPane.showMessageDialog(this, "₹" + amount + " withdrawn successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient balance!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!");
            }
        }
    }

    // Show ATM options after successful login
    private void showATMOptions() {
        getContentPane().removeAll();
        repaint();
        setSize(350, 200);

        checkBalanceBtn = new JButton("Check Balance");
        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");

        checkBalanceBtn.addActionListener(this);
        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);

        add(checkBalanceBtn);
        add(depositBtn);
        add(withdrawBtn);

        revalidate();
    }

    public static void main(String[] args) {
        new ATMSimulation();
    }
}
