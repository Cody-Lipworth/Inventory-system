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

// TODO: Auto-generated Javadoc
/**
 * The Class AdminEditCustomerScreen.
 */
public class AdminEditCustomerScreen extends JFrame {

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
	
	/** The btn edit. */
	private JButton btnEdit;
	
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
					AdminEditCustomerScreen frame = new AdminEditCustomerScreen(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 *
	 * @param selectedUser the selected user
	 */
	public AdminEditCustomerScreen(User selectedUser) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 500);
		contentPane = new JPanel();
		contentPane.setBackground(Color.decode("#035afc"));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		setContentPane(contentPane);
		
		Font headingFont = new Font("Tahoma", Font.BOLD, 18);
		Font normalFont = new Font("Tahoma", Font.PLAIN, 14);
		
		lblHeading = new JLabel("Edit Customer");
		lblHeading.setForeground(Color.WHITE);
		lblHeading.setFont(headingFont);
		lblHeading.setBounds(170, 20, 180, 30);
		contentPane.add(lblHeading);
		
		lblEmail = new JLabel("Email:");
		lblEmail.setForeground(Color.WHITE);
		lblEmail.setFont(normalFont);
		lblEmail.setBounds(50, 70, 100, 25);
		contentPane.add(lblEmail);
		
		txtEmail = new JTextField(selectedUser.getEmail());
		txtEmail.setBounds(160, 70, 200, 25);
		contentPane.add(txtEmail);
		
		lblEmailError = new JLabel("");
		lblEmailError.setForeground(Color.RED);
		lblEmailError.setFont(normalFont);
		lblEmailError.setBounds(33, 100, 397, 20);
		contentPane.add(lblEmailError);
		
		lblPassword = new JLabel("Password:");
		lblPassword.setForeground(Color.WHITE);
		lblPassword.setFont(normalFont);
		lblPassword.setBounds(50, 140, 100, 25);
		contentPane.add(lblPassword);
		
		txtPassword = new JTextField(selectedUser.getPassword());
		txtPassword.setBounds(160, 140, 200, 25);
		contentPane.add(txtPassword);
		
		lblPasswordError = new JLabel("");
		lblPasswordError.setForeground(Color.RED);
		lblPasswordError.setFont(normalFont);
		lblPasswordError.setBounds(23, 170, 407, 20);
		contentPane.add(lblPasswordError);
		
		lblFirstName = new JLabel("First Name:");
		lblFirstName.setForeground(Color.WHITE);
		lblFirstName.setFont(normalFont);
		lblFirstName.setBounds(50, 210, 100, 25);
		contentPane.add(lblFirstName);
		
		txtFirstName = new JTextField(selectedUser.getFirstName());
		txtFirstName.setBounds(160, 210, 200, 25);
		contentPane.add(txtFirstName);
		
		lblFirstNameError = new JLabel("");
		lblFirstNameError.setForeground(Color.RED);
		lblFirstNameError.setFont(normalFont);
		lblFirstNameError.setBounds(38, 240, 392, 20);
		contentPane.add(lblFirstNameError);
		
		lblSurname = new JLabel("Surname:");
		lblSurname.setForeground(Color.WHITE);
		lblSurname.setFont(normalFont);
		lblSurname.setBounds(50, 280, 100, 25);
		contentPane.add(lblSurname);
		
		txtSurname = new JTextField(selectedUser.getSurname());
		txtSurname.setBounds(160, 280, 200, 25);
		contentPane.add(txtSurname);
		
		lblSurnameError = new JLabel("");
		lblSurnameError.setForeground(Color.RED);
		lblSurnameError.setFont(normalFont);
		lblSurnameError.setBounds(50, 310, 380, 20);
		contentPane.add(lblSurnameError);
		
		btnEdit = new JButton("Edit");
		btnEdit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
			String firstName = txtFirstName.getText();
			String surname = txtSurname.getText();
			String email = txtEmail.getText();
			String password = txtPassword.getText();
			
			Validation val = new Validation();
			lblFirstNameError.setText(val.validateName(firstName));
			lblSurnameError.setText(val.validateName(surname));
			lblEmailError.setText(val.validateEmail(email));
			lblPasswordError.setText(val.validatePassword(password));
			if(val.isValid()) {
				selectedUser.setEmail(email);
				selectedUser.setPassword(password);
				selectedUser.setFirstName(firstName);
				selectedUser.setSurname(surname);
				SqlCode.editUser(selectedUser);
				JOptionPane.showMessageDialog(null, "Customer details have been updated.");
				new AdminCustomerScreen().setVisible(true);
				dispose();
			}
			
			
			
			
				
			}
		});
		btnEdit.setBounds(100, 370, 100, 30);
		contentPane.add(btnEdit);
		
		btnBack = new JButton("Back");
		btnBack.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new AdminCustomerScreen().setVisible(true);
				dispose();
			}
		});
		btnBack.setBounds(250, 370, 100, 30);
		contentPane.add(btnBack);
	}
}