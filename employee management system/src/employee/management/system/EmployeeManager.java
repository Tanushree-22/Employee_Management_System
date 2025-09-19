package employee.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;

public class EmployeeManager extends JFrame {
    private JTextArea textArea;
    private JButton deleteButton;
    private JButton loadButton,addDependencyButton;
    private JTextField idField,dependentIdField,relationshipField;
    private Connection connection;

    public EmployeeManager() {
        // Setup UI components
        textArea = new JTextArea(10, 30);
        deleteButton = new JButton("Delete Employee");
        loadButton = new JButton("Load Employees");
        addDependencyButton=new JButton("Add Dependency");
        idField = new JTextField(10);
        dependentIdField=new JTextField(10);
        relationshipField=new JTextField(10);


        JPanel panel = new JPanel();
        panel.add(new JLabel("Employee ID:"));
        panel.add(idField);
        panel.add(deleteButton);
        panel.add(loadButton);
        panel.add(new JLabel("Dependent ID:"));
        panel.add(dependentIdField);
        panel.add(new JLabel("Relationship:"));
        panel.add(relationshipField);
        panel.add(addDependencyButton);

        setLayout(new BorderLayout());
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteEmployee();
            }
        });

        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadEmployees();
            }
        });
        addDependencyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addDependency();
            }
        });



        setTitle("Employee Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);

        // Establish database connection
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/EmployeeDB", "root", "2208");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadEmployees() {
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Employees")) {
            textArea.setText("");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String position = rs.getString("position");
                double salary = rs.getDouble("salary");
                textArea.append("ID: " + id + ", Name: " + name + ", Position: " + position + ", Salary: " + salary + "\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void deleteEmployee() {
        int id = Integer.parseInt(idField.getText());
        try (PreparedStatement selectStmt = connection.prepareStatement("SELECT * FROM Employees WHERE id = ?");
             PreparedStatement deleteStmt = connection.prepareStatement("DELETE FROM Employees WHERE id = ?");
             PreparedStatement insertStmt = connection.prepareStatement("INSERT INTO DeletedEmployees (id, name, position, salary) VALUES (?, ?, ?, ?)")) {

            // Retrieve employee details
            selectStmt.setInt(1, id);
            ResultSet rs = selectStmt.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                String position = rs.getString("position");
                double salary = rs.getDouble("salary");

                // Insert into DeletedEmployees table
                insertStmt.setInt(1, id);
                insertStmt.setString(2, name);
                insertStmt.setString(3, position);
                insertStmt.setDouble(4, salary);
                insertStmt.executeUpdate();

                // Delete from Employees table
                deleteStmt.setInt(1, id);
                deleteStmt.executeUpdate();

                // Append deleted details to file
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("deleted_employees.txt", true))) {
                    writer.write("ID: " + id + ", Name: " + name + ", Position: " + position + ", Salary: " + salary + "\n");
                } catch (IOException e) {
                    e.printStackTrace();
                }

                textArea.append("Deleted Employee - ID: " + id + ", Name: " + name + "\n");
            } else {
                textArea.append("Employee ID " + id + " not found.\n");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private void addDependency() {
        int employeeId = Integer.parseInt(idField.getText());
        int dependentId = Integer.parseInt(dependentIdField.getText());
        String relationship = relationshipField.getText();

        try (PreparedStatement checkEmployeeStmt = connection.prepareStatement("SELECT id FROM Employees WHERE id = ?");
             PreparedStatement checkDependentStmt = connection.prepareStatement("SELECT id FROM Employees WHERE id = ?");
             PreparedStatement insertStmt = connection.prepareStatement("INSERT INTO Dependencies (employee_id, dependent_id, relationship) VALUES (?, ?, ?)")) {

            // Check if employeeId exists
            checkEmployeeStmt.setInt(1, employeeId);
            ResultSet employeeRs = checkEmployeeStmt.executeQuery();
            if (!employeeRs.next()) {
                textArea.append("Employee ID " + employeeId + " does not exist.\n");
                return;
            }

            // Check if dependentId exists
            checkDependentStmt.setInt(1, dependentId);
            ResultSet dependentRs = checkDependentStmt.executeQuery();
            if (!dependentRs.next()) {
                textArea.append("Dependent ID " + dependentId + " does not exist.\n");
                return;
            }

            // Insert dependency
            insertStmt.setInt(1, employeeId);
            insertStmt.setInt(2, dependentId);
            insertStmt.setString(3, relationship);
            insertStmt.executeUpdate();
            textArea.append("Added dependency: Employee ID " + employeeId + " -> Dependent ID " + dependentId + " (" + relationship + ")\n");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeeManager());
    }
}

