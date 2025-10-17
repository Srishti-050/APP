import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ShoppingCartSimulation extends JFrame implements ActionListener {

    JCheckBox laptop, phone, headphones;
    JButton generateBill;
    JTextArea billArea;

    ShoppingCartSimulation() {
        // Frame title
        setTitle("Shopping Cart Simulation");

        // Create checkboxes
        laptop = new JCheckBox("Laptop - ₹60,000");
        phone = new JCheckBox("Phone - ₹30,000");
        headphones = new JCheckBox("Headphones - ₹5,000");

        // Button to generate bill
        generateBill = new JButton("Generate Bill");
        generateBill.addActionListener(this);

        // Text area to display the bill
        billArea = new JTextArea(8, 25);
        billArea.setEditable(false);

        // Panel layout
        setLayout(new FlowLayout());
        add(laptop);
        add(phone);
        add(headphones);
        add(generateBill);
        add(new JScrollPane(billArea));

        // Frame settings
        setSize(350, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Action when button is clicked
    public void actionPerformed(ActionEvent e) {
        int total = 0;
        StringBuilder bill = new StringBuilder("Items Purchased:\n");

        if (laptop.isSelected()) {
            bill.append("Laptop - ₹60,000\n");
            total += 60000;
        }
        if (phone.isSelected()) {
            bill.append("Phone - ₹30,000\n");
            total += 30000;
        }
        if (headphones.isSelected()) {
            bill.append("Headphones - ₹5,000\n");
            total += 5000;
        }

        bill.append("\nTotal: ₹" + total);
        billArea.setText(bill.toString());
    }

    // Main method
    public static void main(String[] args) {
        new ShoppingCartSimulation();
    }
}
