package UnitThree;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SwingMenu {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Swing Menu");
        frame.setSize(550, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.getContentPane().setBackground(
                new Color(245, 248, 255));

        // ================= MENU BAR =================
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem newItem = new JMenuItem("New");
        JMenuItem saveItem = new JMenuItem("Save");
        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem aboutItem = new JMenuItem("About");

        fileMenu.add(newItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        frame.setJMenuBar(menuBar);

        // ================= TITLE =================
        JLabel title = new JLabel("User Registration Form");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(120, 20, 300, 30);
        frame.add(title);

        // ================= FORM =================
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(80, 100, 100, 25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(180, 100, 200, 25);
        frame.add(nameField);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(180, 160, 100, 30);
        frame.add(submitBtn);

        // ================= ACTION EVENTS =================

        // Button Event
        submitBtn.addActionListener(e -> {
            String name = nameField.getText();
            JOptionPane.showMessageDialog(frame,
                    "Registration Successful!\nName: " + name);
        });

        // New Menu Event
        newItem.addActionListener(e -> {
            nameField.setText("");
            JOptionPane.showMessageDialog(frame,
                    "New Form Created");
        });

        // Save Menu Event
        saveItem.addActionListener(e ->
                JOptionPane.showMessageDialog(frame,
                "Data Saved Successfully"));

        // Exit Menu Event
        exitItem.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to exit?",
                    "Exit",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        // About Menu Event
        aboutItem.addActionListener(e ->
                JOptionPane.showMessageDialog(frame,
                "Registration Form\nVersion 1.0"));

        frame.setVisible(true);
    }
}
