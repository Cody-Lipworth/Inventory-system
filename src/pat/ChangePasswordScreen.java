package pat;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class ChangePasswordScreen.
 */
public class ChangePasswordScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt old password. */
    private JTextField txtOldPassword;
    
    /** The txt new password. */
    private JTextField txtNewPassword;

    /**
     * Launch the application.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ChangePasswordScreen frame = new ChangePasswordScreen();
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
    public ChangePasswordScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#035afc"));
        setContentPane(contentPane);

        // Heading Label
        JLabel lblHeading = new JLabel("Change Password");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
        lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
        lblHeading.setBounds(100, 20, 250, 30);
        contentPane.add(lblHeading);

        // Old Password Label
        JLabel lblOldPassword = new JLabel("Old Password:");
        lblOldPassword.setForeground(Color.WHITE);
        lblOldPassword.setFont(lblOldPassword.getFont().deriveFont(14f));
        lblOldPassword.setBounds(50, 70, 120, 25);
        contentPane.add(lblOldPassword);

        // Old Password TextField
        txtOldPassword = new JTextField();
        txtOldPassword.setBounds(180, 70, 200, 25);
        contentPane.add(txtOldPassword);
        PasswordSecurity obj = new PasswordSecurity();
        
        if (LoginScreen.currentUser == null) {
        	JOptionPane.showMessageDialog(null, "You need to login to change your password.");
        }
        else {
        	txtOldPassword.setText(LoginScreen.currentUser.getPassword());
        }

        // New Password Label
        JLabel lblNewPassword = new JLabel("New Password:");
        lblNewPassword.setForeground(Color.WHITE);
        lblNewPassword.setFont(lblNewPassword.getFont().deriveFont(14f));
        lblNewPassword.setBounds(50, 110, 120, 25);
        contentPane.add(lblNewPassword);
        

        // New Password TextField
        txtNewPassword = new JTextField();
        txtNewPassword.setBounds(180, 110, 200, 25);
        contentPane.add(txtNewPassword);
        
        JLabel lblErrorPassword = new JLabel("");
        lblErrorPassword.setForeground(Color.RED);
        lblErrorPassword.setFont(lblErrorPassword.getFont().deriveFont(14f));
        lblErrorPassword.setBounds(6, 133, 421, 25);
        contentPane.add(lblErrorPassword);

        // Change Password Button
        JButton btnChangePassword = new JButton("Change Password");
        btnChangePassword.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String password = txtNewPassword.getText();
        		
        		Validation val = new Validation();
        		lblErrorPassword.setText(val.validatePassword(password));
        		if(val.isValid()) {
        			
        			int userID = LoginScreen.currentUser.getUserID();
            		SqlCode.changePassword(password, userID);
            		JOptionPane.showMessageDialog(null, "Password has been changed.");
            		LoginScreen.currentUser.setPassword(password);
        		}
        		
        	}
        });
        btnChangePassword.setFont(btnChangePassword.getFont().deriveFont(14f));
        btnChangePassword.setBounds(50, 170, 160, 30);
        contentPane.add(btnChangePassword);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new AdminMainScreen().setVisible(true);
        		dispose();
        }});
        btnBack.setFont(btnBack.getFont().deriveFont(14f));
        btnBack.setBounds(250, 170, 130, 30);
        contentPane.add(btnBack);
       
    }
}
