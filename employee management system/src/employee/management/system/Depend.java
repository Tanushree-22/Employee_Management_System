
package employee.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Depend extends JFrame implements ActionListener {
    Random ran = new Random();
    int number = ran.nextInt(999999);

    JTextField tEmpID, tName, tRelation, tDOB;
    JButton add, back;

    Depend() {
        getContentPane().setBackground(new Color(163, 255, 188));

        JLabel heading = new JLabel("Add Dependent Detail");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 25));
        add(heading);

        JLabel empIDLabel = new JLabel("Employee ID");
        empIDLabel.setBounds(50, 150, 150, 30);
        empIDLabel.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(empIDLabel);

        tEmpID = new JTextField();
        tEmpID.setBounds(200, 150, 150, 30);
        tEmpID.setBackground(new Color(177, 252, 197));
        add(tEmpID);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(400, 150, 150, 30);
        nameLabel.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(nameLabel);

        tName = new JTextField();
        tName.setBounds(600, 150, 150, 30);
        tName.setBackground(new Color(177, 252, 197));
        add(tName);

        JLabel relationLabel = new JLabel("Relationship");
        relationLabel.setBounds(50, 200, 150, 30);
        relationLabel.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(relationLabel);

        tRelation = new JTextField();
        tRelation.setBounds(200, 200, 150, 30);
        tRelation.setBackground(new Color(177, 252, 197));
        add(tRelation);

        JLabel dobLabel = new JLabel("Date of Birth");
        dobLabel.setBounds(400, 200, 150, 30);
        dobLabel.setFont(new Font("SAN_SERIF", Font.BOLD, 20));
        add(dobLabel);

        tDOB = new JTextField();
        tDOB.setBounds(600, 200, 150, 30);
        tDOB.setBackground(new Color(177, 252, 197));
        add(tDOB);

        add = new JButton("ADD");
        add.setBounds(450, 300, 150, 40);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("BACK");
        back.setBounds(250, 300, 150, 40);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(900, 400);
        setLayout(null);
        setLocation(300, 50);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add) {
            String empID = tEmpID.getText();
            String name = tName.getText();
            String relation = tRelation.getText();
            String dob = tDOB.getText();

            // Assuming you have a database connection and can insert the data
            try {
                conn c = new conn();
                String query = "insert into dependency1234 (empID, name, relation, dob) values ('" +
                        empID + "', '" + name + "', '" + relation + "', '" + dob + "')";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Dependent details added successfully");
                setVisible(false);
                new Main_class(); // Replace with appropriate class to go back to main menu
            } catch (Exception ex) {
                ex.printStackTrace();
            }

        } else {
            setVisible(false);
            new Main_class(); // Replace with appropriate class to go back to main menu
        }
    }

    public static void main(String[] args) {
        new Depend();
    }
}