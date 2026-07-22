package pat;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

// TODO: Auto-generated Javadoc
/**
 * The Class ProductInfoScreen.
 */
public class ProductInfoScreen extends JFrame {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The content pane. */
	private JPanel contentPane;
	
	/** The text area. */
	private JTextArea textArea;

	/**
	 * Instantiates a new product info screen.
	 *
	 * @param product the product
	 */
	public ProductInfoScreen(Product product) {
		setTitle("Product Info");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 462, 350);
		contentPane = new JPanel();
		contentPane.setBackground(Color.decode("#035afc"));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		// Heading label
		JLabel headingLabel = new JLabel("Product Details");
		headingLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		headingLabel.setForeground(Color.WHITE);
		headingLabel.setBounds(120, 10, 200, 30);
		contentPane.add(headingLabel);
		
		// Text area to display product details
		textArea = new JTextArea();
		textArea.setEditable(false);
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
		textArea.setLineWrap(true);
		textArea.setWrapStyleWord(true);
		ProductArray productA = new ProductArray();
		textArea.setText(productA.formatProductDetails(product));

		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setBounds(10, 50, 446, 200);
		contentPane.add(scrollPane);

		// Close button
		JButton btnClose = new JButton("Close");
		btnClose.setBounds(150, 260, 100, 30);
		contentPane.add(btnClose);
		btnClose.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(LoginScreen.currentUser.getRole().equalsIgnoreCase("Admin")) {
					new ProductScreen().setVisible(true);
					dispose();
				}
					else {
						new CustomerViewProductsScreen().setVisible(true);
						dispose();
					}
					
				}
				
				
				
			}
		);
	}

}