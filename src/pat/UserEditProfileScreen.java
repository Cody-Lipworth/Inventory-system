package pat;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class UserEditProfileScreen.
 */
public class UserEditProfileScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt password. */
    private JTextField txtFirstName, txtSurname, txtEmail, txtPassword;
    
    /** The lbl password error. */
    private JLabel lblFirstNameError, lblSurnameError, lblEmailError, lblPasswordError;

    /**
     * The main method.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    UserEditProfileScreen frame = new UserEditProfileScreen();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Instantiates a new user edit profile screen.
     */
    public UserEditProfileScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        contentPane = new JPanel();
        contentPane.setBackground(Color.decode("#035afc"));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblHeading = new JLabel("Edit Profile");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
        lblHeading.setBounds(180, 10, 200, 30);
        contentPane.add(lblHeading);

        // First Name
        JLabel lblFirstName = new JLabel("First Name:");
        lblFirstName.setForeground(Color.WHITE);
        lblFirstName.setBounds(50, 60, 100, 25);
        contentPane.add(lblFirstName);

        txtFirstName = new JTextField(LoginScreen.currentUser.getFirstName());
        txtFirstName.setBounds(160, 60, 250, 25);
        contentPane.add(txtFirstName);

        lblFirstNameError = new JLabel("");
        lblFirstNameError.setForeground(Color.RED);
        lblFirstNameError.setBounds(6, 85, 460, 15);
        contentPane.add(lblFirstNameError);

        // Surname
        JLabel lblSurname = new JLabel("Surname:");
        lblSurname.setForeground(Color.WHITE);
        lblSurname.setBounds(50, 110, 100, 25);
        contentPane.add(lblSurname);

        txtSurname = new JTextField(LoginScreen.currentUser.getSurname());
        txtSurname.setBounds(160, 110, 250, 25);
        contentPane.add(txtSurname);

        lblSurnameError = new JLabel("");
        lblSurnameError.setForeground(Color.RED);
        lblSurnameError.setBounds(50, 135, 444, 15);
        contentPane.add(lblSurnameError);

        // Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(50, 160, 100, 25);
        contentPane.add(lblEmail);

        txtEmail = new JTextField(LoginScreen.currentUser.getEmail());
        txtEmail.setBounds(160, 160, 250, 25);
        contentPane.add(txtEmail);

        lblEmailError = new JLabel("");
        lblEmailError.setForeground(Color.RED);
        lblEmailError.setBounds(50, 185, 450, 15);
        contentPane.add(lblEmailError);

        // Password
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setBounds(50, 210, 100, 25);
        contentPane.add(lblPassword);

        txtPassword = new JTextField(LoginScreen.currentUser.getPassword());
        txtPassword.setBounds(160, 210, 250, 25);
        contentPane.add(txtPassword);

        lblPasswordError = new JLabel("");
        lblPasswordError.setForeground(Color.RED);
        lblPasswordError.setBounds(19, 235, 460, 15);
        contentPane.add(lblPasswordError);

        // Buttons
        JButton btnEditProfile = new JButton("Edit Profile");
        btnEditProfile.setFont(btnEditProfile.getFont().deriveFont(14f));
        btnEditProfile.setBounds(160, 270, 120, 30);
        contentPane.add(btnEditProfile);

        JButton btnBack = new JButton("Back");
        btnBack.setFont(btnBack.getFont().deriveFont(14f));
        btnBack.setBounds(290, 270, 120, 30);
        contentPane.add(btnBack);

        // Action Listeners
        btnEditProfile.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
                String firstname = txtFirstName.getText();
                String surname = txtSurname.getText();
                String email = txtEmail.getText();
                String password = txtPassword.getText();
                
                Validation val = new Validation();
    			lblFirstNameError.setText(val.validateName(firstname));
    			lblSurnameError.setText(val.validateName(surname));
    			lblEmailError.setText(val.validateEmail(email));
    			lblPasswordError.setText(val.validatePassword(password));
    			if(val.isValid()) {

                    LoginScreen.currentUser.setFirstName(firstname);
                    LoginScreen.currentUser.setSurname(surname);
                    LoginScreen.currentUser.setEmail(email);
                    LoginScreen.currentUser.setPassword(password);
                    SqlCode.editUser(LoginScreen.currentUser);

                    JOptionPane.showMessageDialog(null, "Your profile has been edited.");
    			}
    		
            }
        });

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CustomerMainScreen().setVisible(true);
                dispose();
            }
        });
    }
}