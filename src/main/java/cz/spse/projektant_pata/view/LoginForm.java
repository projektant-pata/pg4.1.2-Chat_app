package cz.spse.projektant_pata.view;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JDialog{
    private JPanel centerPanel;
    private JLabel nameLabel;
    private JTextField nameTextField;
    private JButton loginButton;

    public LoginForm() {
        setTitle("Login Form");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setResizable(false);
        setModal(true);

        // Centrální panel
        centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 20));
        nameLabel = new JLabel("Set your Username:");
        nameTextField = new JTextField(15);
        centerPanel.add(nameLabel);
        centerPanel.add(nameTextField);

        add(centerPanel, BorderLayout.CENTER);

        // Panel pro tlačítko
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        loginButton = new JButton("Login");
        buttonPanel.add(loginButton);

        add(buttonPanel, BorderLayout.SOUTH);


        loginButton.addActionListener(e -> {
            String username = nameTextField.getText().trim();
            if (!username.isEmpty()) {
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Please enter a username");
            }
        });
    }

    public String getUsername() {
        return nameTextField.getText().trim();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginForm frame = new LoginForm();
            frame.setVisible(true);
        });
    }
}
