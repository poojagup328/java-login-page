import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage extends JFrame implements ActionListener {
    JTextField emailField;
    JPasswordField passwordField;
    JButton loginButton, signupButton;

    LoginPage() {
        setTitle("Login");
        setSize(400, 200);
        setLayout(null);

        JLabel emailLabel = new JLabel("Email:"); emailLabel.setBounds(50, 30, 100, 30); add(emailLabel);
        emailField = new JTextField(); emailField.setBounds(150, 30, 150, 30); add(emailField);

        JLabel passwordLabel = new JLabel("Password:"); passwordLabel.setBounds(50, 70, 100, 30); add(passwordLabel);
        passwordField = new JPasswordField(); passwordField.setBounds(150, 70, 150, 30); add(passwordField);

        loginButton = new JButton("Login");
        loginButton.setBounds(50, 120, 100, 30); loginButton.addActionListener(this); add(loginButton);

        signupButton = new JButton("Signup");
        signupButton.setBounds(200, 120, 100, 30); signupButton.addActionListener(this); add(signupButton);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signupButton) {
            new SignupPage();
            dispose();
        } else {
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());

            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM users WHERE email=? AND password=?");
                ps.setString(1, email);
                ps.setString(2, password);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");
                    new DashboardPage(); // go to dashboard
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Credentials");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new LoginPage();
    }
}
