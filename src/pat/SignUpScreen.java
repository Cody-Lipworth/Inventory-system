package pat;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

// TODO: Auto-generated Javadoc
/**
 * The Class SignUpScreen.
 */
public class SignUpScreen extends JFrame {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/** The content pane. */
	private JPanel contentPane;
	
	/** The lbl heading. */
	// Components
	private JLabel lblHeading;
	
	/** The lbl email. */
	private JLabel lblEmail;
	
	/** The lbl password. */
	private JLabel lblPassword;
	
	/** The lbl first name. */
	private JLabel lblFirstName;
	
	/** The lbl surname. */
	private JLabel lblSurname;
	
	/** The txt email. */
	private JTextField txtEmail;
	
	/** The txt password. */
	private JTextField txtPassword;
	
	/** The txt first name. */
	private JTextField txtFirstName;
	
	/** The txt surname. */
	private JTextField txtSurname;
	
	/** The lbl email error. */
	private JLabel lblEmailError;
	
	/** The lbl password error. */
	private JLabel lblPasswordError;
	
	/** The lbl first name error. */
	private JLabel lblFirstNameError;
	
	/** The lbl surname error. */
	private JLabel lblSurnameError;
	
	/** The btn sign up. */
	private JButton btnSignUp;
	
	/** The btn back. */
	private JButton btnBack;

	/**
	 * Launch the application.
	 *
	 * @param args the arguments
	 */
	public static void main(String[] args) {
		java.awt.EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SignUpScreen frame = new SignUpScreen();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public SignUpScreen() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 500);
		contentPane = new JPanel();
		contentPane.setBackground(Color.decode("#035afc"));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		Font headingFont = new Font("Tahoma", Font.BOLD, 18);
		Font normalFont = new Font("Tahoma", Font.PLAIN, 14);
		
		lblHeading = new JLabel("Sign Up");
		lblHeading.setForeground(Color.WHITE);
		lblHeading.setFont(headingFont);
		lblHeading.setBounds(170, 20, 120, 30);
		contentPane.add(lblHeading);
		
		lblEmail = new JLabel("Email:");
		lblEmail.setForeground(Color.WHITE);
		lblEmail.setFont(normalFont);
		lblEmail.setBounds(50, 70, 100, 25);
		contentPane.add(lblEmail);
		
		txtEmail = new JTextField();
		txtEmail.setBounds(160, 70, 200, 25);
		contentPane.add(txtEmail);
		
		lblEmailError = new JLabel("");
		lblEmailError.setHorizontalAlignment(SwingConstants.CENTER);
		lblEmailError.setForeground(Color.RED);
		lblEmailError.setFont(normalFont);
		lblEmailError.setBounds(0, 107, 444, 20);
		contentPane.add(lblEmailError);
		
		lblPassword = new JLabel("Password:");
		lblPassword.setForeground(Color.WHITE);
		lblPassword.setFont(normalFont);
		lblPassword.setBounds(50, 140, 100, 25);
		contentPane.add(lblPassword);
		
		txtPassword = new JTextField();
		txtPassword.setBounds(160, 140, 200, 25);
		contentPane.add(txtPassword);
		
		lblPasswordError = new JLabel("");
		lblPasswordError.setHorizontalAlignment(SwingConstants.CENTER);
		lblPasswordError.setForeground(Color.RED);
		lblPasswordError.setFont(normalFont);
		lblPasswordError.setBounds(6, 170, 438, 20);
		contentPane.add(lblPasswordError);
		
		lblFirstName = new JLabel("First Name:");
		lblFirstName.setForeground(Color.WHITE);
		lblFirstName.setFont(normalFont);
		lblFirstName.setBounds(50, 210, 100, 25);
		contentPane.add(lblFirstName);
		
		txtFirstName = new JTextField();
		txtFirstName.setBounds(160, 210, 200, 25);
		contentPane.add(txtFirstName);
		
		lblFirstNameError = new JLabel("");
		lblFirstNameError.setHorizontalAlignment(SwingConstants.CENTER);
		lblFirstNameError.setForeground(Color.RED);
		lblFirstNameError.setFont(normalFont);
		lblFirstNameError.setBounds(0, 240, 450, 20);
		contentPane.add(lblFirstNameError);
		
		lblSurname = new JLabel("Surname:");
		lblSurname.setForeground(Color.WHITE);
		lblSurname.setFont(normalFont);
		lblSurname.setBounds(50, 280, 100, 25);
		contentPane.add(lblSurname);
		
		txtSurname = new JTextField();
		txtSurname.setBounds(160, 280, 200, 25);
		contentPane.add(txtSurname);
		
		lblSurnameError = new JLabel("");
		lblSurnameError.setHorizontalAlignment(SwingConstants.CENTER);
		lblSurnameError.setForeground(Color.RED);
		lblSurnameError.setFont(normalFont);
		lblSurnameError.setBounds(0, 310, 444, 20);
		contentPane.add(lblSurnameError);
		
		btnSignUp = new JButton("Sign Up");
		btnSignUp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			String firstName = txtFirstName.getText();
			String surname = txtSurname.getText();
			String email = txtEmail.getText();
			String password = txtPassword.getText();
			String encryptedPassword = PasswordSecurity.encrypt(password);
			
			Validation val = new Validation();
			lblFirstNameError.setText(val.validateName(firstName));
			lblSurnameError.setText(val.validateName(surname));
			lblEmailError.setText(val.validateEmail(email));
			lblPasswordError.setText(val.validatePassword(password));
			
			if(val.isValid()) {
				User userSignUp = new User(email,encryptedPassword,firstName,surname);
				SqlCode.addUser(userSignUp);
				JOptionPane.showMessageDialog(null, "Your profile has been create, please login to continue.");
				new LoginScreen().setVisible(true);
				dispose();
			}
			
				
			}
		});
		btnSignUp.setBounds(100, 370, 100, 30);
		contentPane.add(btnSignUp);
		
		btnBack = new JButton("Back");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new LoginScreen().setVisible(true);
				dispose();
			}
		});
		btnBack.setBounds(250, 370, 100, 30);
		contentPane.add(btnBack);
	}
}