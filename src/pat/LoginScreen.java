package pat;


import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.border.EmptyBorder;

// TODO: Auto-generated Javadoc
/**
 * The Class LoginScreen.
 */
public class LoginScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The current user. */
    public static User currentUser = null;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt email. */
    private JTextField txtEmail;
    
    /** The txt password. */
    private JPasswordField txtPassword;
    
    /** The btn exit. */
    private JButton btnLogin, btnSignup, btnExit;
    
    /** The lbl password. */
    private JLabel lblHeading, lblEmail, lblPassword;

    /**
     * The main method.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    LoginScreen frame = new LoginScreen();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Instantiates a new login screen.
     */
    public LoginScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#035afc"));
        setContentPane(contentPane);
        
        lblHeading = new JLabel("Login Screen");
        lblHeading.setFont(new Font("Arial", Font.BOLD, 18));
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setBounds(160, 20, 150, 30);
        contentPane.add(lblHeading);
        
        lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 14));
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setBounds(50, 70, 100, 25);
        contentPane.add(lblEmail);
        
        txtEmail = new JTextField();
        txtEmail.setBounds(150, 70, 200, 25);
        contentPane.add(txtEmail);
        
        lblPassword = new JLabel("Password:");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setBounds(50, 110, 100, 25);
        contentPane.add(lblPassword);
        
        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 110, 200, 25);
        contentPane.add(txtPassword);
        
        JLabel lblErrorLogin = new JLabel("");
        lblErrorLogin.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblErrorLogin.setForeground(Color.RED);
        lblErrorLogin.setBounds(6, 213, 438, 15);
        contentPane.add(lblErrorLogin);
        
        btnLogin = new JButton("Login");
        btnLogin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String email = txtEmail.getText();
                String password = new String(txtPassword.getPassword());
                UserArray users = new UserArray();
                currentUser = null;

                for (int i = 0; i < users.getSize(); i++) {
                    User u = users.getUserAt(i);
                    if (u != null && u.getEmail().equalsIgnoreCase(email)) {
                        if (PasswordSecurity.matches(password, u.getPassword())) {
                            currentUser = u;
                            break;
                        }
                    }
                }

                if (currentUser == null) {
                    lblErrorLogin.setText("Invalid email or password.");
                } else {
                    if (currentUser.getRole().equalsIgnoreCase("Admin")) {
                        new AdminMainScreen().setVisible(true);
                    } else {
                        new CustomerMainScreen().setVisible(true);
                    }
                    dispose();
                }
            }
        });
        	
        btnLogin.setBounds(50, 160, 100, 30);
        contentPane.add(btnLogin);
        
        btnSignup = new JButton("Sign Up");
        btnSignup.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new SignUpScreen().setVisible(true);
        		dispose();
        	}
        });
        btnSignup.setBounds(170, 160, 100, 30);
        contentPane.add(btnSignup);
        
        btnExit = new JButton("Exit");
        btnExit.setBounds(290, 160, 100, 30);
        contentPane.add(btnExit);
        
       
        
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}
