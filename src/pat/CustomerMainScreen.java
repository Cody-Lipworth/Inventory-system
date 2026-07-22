package pat;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomerMainScreen.
 */
public class CustomerMainScreen extends JFrame {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;
	
	/** The content pane. */
	private JPanel contentPane;

	/**
	 * Launch the application.
	 *
	 * @param args the arguments
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CustomerMainScreen frame = new CustomerMainScreen();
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
	public CustomerMainScreen() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(null);
		contentPane.setBackground(Color.decode("#035afc"));
		setContentPane(contentPane);

		// Heading Label
		JLabel lblHeading = new JLabel("Customer Dashboard");
		lblHeading.setForeground(Color.WHITE);
		lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
		lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
		lblHeading.setBounds(150, 20, 200, 30);
		contentPane.add(lblHeading);

		// Products button
		JButton btnProducts = new JButton("Products");
		btnProducts.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new CustomerViewProductsScreen().setVisible(true);
				dispose();
			}
		});
		btnProducts.setFont(btnProducts.getFont().deriveFont(14f));
		btnProducts.setBounds(170, 120, 150, 30);
		contentPane.add(btnProducts);

		// Orders button
		JButton btnOrders = new JButton("Orders");
		btnOrders.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new CustomerOrderScreen().setVisible(true);
				dispose();
			}
		});
		btnOrders.setFont(btnOrders.getFont().deriveFont(14f));
		btnOrders.setBounds(170, 170, 150, 30);
		contentPane.add(btnOrders);

		// Exit button
		JButton btnEditProfile = new JButton("Edit Profile");
		btnEditProfile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new UserEditProfileScreen().setVisible(true);
				dispose();
			}
		});
		btnEditProfile.setFont(btnEditProfile.getFont().deriveFont(14f));
		btnEditProfile.setBounds(170, 212, 150, 30);
		contentPane.add(btnEditProfile);
		
		JButton btnExit = new JButton("Exit");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		btnExit.setFont(btnExit.getFont().deriveFont(14f));
		btnExit.setBounds(170, 254, 150, 30);
		contentPane.add(btnExit);
	}
}