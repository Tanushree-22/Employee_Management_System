
package employee.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class View_Dependency extends JFrame implements ActionListener {

    JTable table;
    Choice choiceEmployee;
    JButton searchBtn, printBtn, updateBtn, backBtn;

    View_Dependency() {
        getContentPane().setBackground(new Color(255, 131, 122));

        JLabel searchLabel = new JLabel("Search by Employee ID");
        searchLabel.setBounds(20, 20, 150, 20);
        add(searchLabel);

        choiceEmployee = new Choice();
        choiceEmployee.setBounds(180, 20, 150, 20);
        add(choiceEmployee);

        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select empId from employee");
            while (resultSet.next()) {
                choiceEmployee.add(resultSet.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();
        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from dependency");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(20, 100, 860, 550);
        add(scrollPane);

        searchBtn = new JButton("Search");
        searchBtn.setBounds(350, 20, 80, 20);
        searchBtn.addActionListener(this);
        add(searchBtn);

        printBtn = new JButton("Print");
        printBtn.setBounds(450, 20, 80, 20);
        printBtn.addActionListener(this);
        add(printBtn);

        updateBtn = new JButton("Update");
        updateBtn.setBounds(550, 20, 80, 20);
        updateBtn.addActionListener(this);
        add(updateBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(650, 20, 80, 20);
        backBtn.addActionListener(this);
        add(backBtn);

        setSize(900, 700);
        setLayout(null);
        setLocation(300, 50);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchBtn) {
            String selectedEmpId = choiceEmployee.getSelectedItem();
            String query = "select * from dependency where empId = '" + selectedEmpId + "'";
            try {
                conn c = new conn();
                ResultSet resultSet = c.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == printBtn) {
            try {
                table.print();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }  else if (e.getSource() == backBtn) {
            setVisible(false);
            new Main_class();
        }
    }

    public static void main(String[] args) {
        new View_Dependency();
    }
}