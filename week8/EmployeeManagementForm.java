import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class EmployeeManagementForm extends JFrame implements ActionListener {

    // Input fields
    JTextField nameField, deptField, salaryField;
    JButton addButton;
    JTable table;
    DefaultTableModel model;

    EmployeeManagementForm() {
        setTitle("Employee Management Form");
        setLayout(new FlowLayout());

        // Labels and Text Fields
        add(new JLabel("Name:"));
        nameField = new JTextField(10);
        add(nameField);

        add(new JLabel("Department:"));
        deptField = new JTextField(10);
        add(deptField);

        add(new JLabel("Salary:"));
        salaryField = new JTextField(10);
        add(salaryField);

        // Button
        addButton = new JButton("Add Employee");
        addButton.addActionListener(this);
        add(addButton);

        // Table setup
        String[] columns = {"Name", "Department", "Salary"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        // Scroll pane for table
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(350, 150));
        add(scrollPane);

        // Frame settings
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Action for Add Employee button
    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        String dept = deptField.getText();
        String salary = salaryField.getText();

        // Basic validation
        if (name.isEmpty() || dept.isEmpty() || salary.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
        } else {
            model.addRow(new Object[]{name, dept, salary});
            nameField.setText("");
            deptField.setText("");
            salaryField.setText("");
        }
    }

    // Main method
    public static void main(String[] args) {
        new EmployeeManagementForm();
    }
}
