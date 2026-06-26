package UnitThree;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class RegistrationForm {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Registration Form");
        frame.setSize(550, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(245, 248, 255));

        // Title
        JLabel title = new JLabel("User Registration Form");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(120, 20, 300, 30);
        frame.add(title);

        Font labelFont = new Font("Arial", Font.BOLD, 14);

        // Name
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setFont(labelFont);
        nameLabel.setBounds(50, 80, 100, 25);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(170, 80, 220, 30);
        frame.add(nameField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(labelFont);
        emailLabel.setBounds(50, 130, 100, 25);
        frame.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(170, 130, 220, 30);
        frame.add(emailField);

        // Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(labelFont);
        passwordLabel.setBounds(50, 180, 100, 25);
        frame.add(passwordLabel);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(170, 180, 220, 30);
        frame.add(passwordField);

        // Gender
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setFont(labelFont);
        genderLabel.setBounds(50, 230, 100, 25);
        frame.add(genderLabel);

        JRadioButton maleRadio = new JRadioButton("Male");
        maleRadio.setBounds(170, 230, 80, 25);
        maleRadio.setBackground(new Color(245, 248, 255));

        JRadioButton femaleRadio = new JRadioButton("Female");
        femaleRadio.setBounds(260, 230, 100, 25);
        femaleRadio.setBackground(new Color(245, 248, 255));

        ButtonGroup group = new ButtonGroup();
        group.add(maleRadio);
        group.add(femaleRadio);

        frame.add(maleRadio);
        frame.add(femaleRadio);

        // Country
        JLabel countryLabel = new JLabel("Country:");
        countryLabel.setFont(labelFont);
        countryLabel.setBounds(50, 280, 100, 25);
        frame.add(countryLabel);

        String[] countries = {
                "-- Select Country --",
                "Nepal",
                "India",
                "China",
                "USA",
                "Japan"
        };

        JComboBox<String> countryCombo = new JComboBox<>(countries);
        countryCombo.setBounds(170, 280, 220, 30);
        frame.add(countryCombo);

        // Hobbies (Checkbox)
        JLabel hobbyLabel = new JLabel("Hobbies:");
        hobbyLabel.setFont(labelFont);
        hobbyLabel.setBounds(50, 330, 100, 25);
        frame.add(hobbyLabel);

        JCheckBox music = new JCheckBox("Music");
        music.setBounds(170, 330, 80, 25);
        music.setBackground(new Color(245, 248, 255));

        JCheckBox sports = new JCheckBox("Sports");
        sports.setBounds(260, 330, 80, 25);
        sports.setBackground(new Color(245, 248, 255));

        JCheckBox reading = new JCheckBox("Reading");
        reading.setBounds(350, 330, 100, 25);
        reading.setBackground(new Color(245, 248, 255));

        frame.add(music);
        frame.add(sports);
        frame.add(reading);

        // Skills (JList)
        JLabel skillLabel = new JLabel("Skills:");
        skillLabel.setFont(labelFont);
        skillLabel.setBounds(50, 380, 100, 25);
        frame.add(skillLabel);

        String[] skills = {
                "Java",
                "Python",
                "Flutter",
                "C#",
                "PHP"
        };

        JList<String> skillList = new JList<>(skills);
        skillList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        JScrollPane scrollPane = new JScrollPane(skillList);
        scrollPane.setBounds(170, 380, 150, 80);
        frame.add(scrollPane);

        // Register Button    ----> https://justpaste.it/2re6b
        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(210, 480, 120, 40);
        registerBtn.setBackground(new Color(70, 130, 180));
        registerBtn.setFocusPainted(false);
        frame.setLocationRelativeTo(null);
        frame.add(registerBtn);

        // Button Action
        registerBtn.addActionListener(e -> {

            String name = nameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            String gender = "";
            if (maleRadio.isSelected()) {
                gender = "Male";
            } else if (femaleRadio.isSelected()) {
                gender = "Female";
            }

            String country = countryCombo.getSelectedItem().toString();

            // Hobbies
            String hobbies = "";
            if (music.isSelected()) {
                hobbies += "Music ";
            }
            if (sports.isSelected()) {
                hobbies += "Sports ";
            }
            if (reading.isSelected()) {
                hobbies += "Reading ";
            }

            // Skills
            List<String> selectedSkills = skillList.getSelectedValuesList();
            String skillsData = String.join(", ", selectedSkills);

            String message =
                    "Registration Successful!\n\n" +
                            "Name: " + name + "\n" +
                            "Email: " + email + "\n" +
                            "Password: "+password+ "\n" +
                            "Gender: " + gender + "\n" +
                            "Country: " + country + "\n" +
                            "Hobbies: " + hobbies + "\n" +
                            "Skills: " + skillsData;

            JOptionPane.showMessageDialog(
                    frame,
                    message,
                    "Registration Details",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        frame.setVisible(true);
    }
}