package pat;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class AddProductScreen.
 */
public class AddProductScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt cost. */
    private JTextField txtName, txtDescription, txtCost;
    
    /** The cmb category. */
    private JComboBox<String> cmbCategory;
    
    /** The spn qty. */
    private JSpinner spnQty;
    
    /**
     * Launch the application.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AddProductScreen frame = new AddProductScreen();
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
    public AddProductScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#035afc"));
        setContentPane(contentPane);

        // Heading Label
        JLabel lblHeading = new JLabel("Add New Product");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
        lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
        lblHeading.setBounds(150, 10, 200, 30);
        contentPane.add(lblHeading);

        // Name Label & TextField
        JLabel lblName = new JLabel("Name:");
        lblName.setForeground(Color.WHITE);
        lblName.setBounds(50, 50, 100, 25);
        contentPane.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(150, 50, 250, 25);
        contentPane.add(txtName);
        JLabel lblNameError = new JLabel("");
        lblNameError.setForeground(Color.RED);
        lblNameError.setBounds(6, 75, 488, 20);
        contentPane.add(lblNameError);

        // Category Label & ComboBox
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setForeground(Color.WHITE);
        lblCategory.setBounds(50, 100, 100, 25);
        contentPane.add(lblCategory);
        String[] categories = {"Bags", "Hats", "Shoes"};
        cmbCategory = new JComboBox<>(categories);
        cmbCategory.setBounds(150, 100, 250, 25);
        contentPane.add(cmbCategory);
        JLabel lblCategoryError = new JLabel("");
        lblCategoryError.setForeground(Color.RED);
        lblCategoryError.setBounds(17, 125, 463, 20);
        contentPane.add(lblCategoryError);

        // Description Label & TextField
        JLabel lblDescription = new JLabel("Description:");
        lblDescription.setForeground(Color.WHITE);
        lblDescription.setBounds(50, 150, 100, 25);
        contentPane.add(lblDescription);
        txtDescription = new JTextField();
        txtDescription.setBounds(150, 150, 250, 25);
        contentPane.add(txtDescription);
        JLabel lblDescriptionError = new JLabel("");
        lblDescriptionError.setForeground(Color.RED);
        lblDescriptionError.setBounds(17, 175, 483, 20);
        contentPane.add(lblDescriptionError);

        // Cost Label & TextField
        JLabel lblCost = new JLabel("Cost:");
        lblCost.setForeground(Color.WHITE);
        lblCost.setBounds(50, 200, 100, 25);
        contentPane.add(lblCost);
        txtCost = new JTextField();
        txtCost.setBounds(150, 200, 250, 25);
        contentPane.add(txtCost);
        JLabel lblCostError = new JLabel("");
        lblCostError.setForeground(Color.RED);
        lblCostError.setBounds(33, 225, 447, 20);
        contentPane.add(lblCostError);

        // Quantity Label & Spinner
        JLabel lblQty = new JLabel("Quantity:");
        lblQty.setForeground(Color.WHITE);
        lblQty.setBounds(50, 250, 100, 25);
        contentPane.add(lblQty);
        spnQty = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        spnQty.setBounds(150, 250, 250, 25);
        contentPane.add(spnQty);
        JLabel lblQtyError = new JLabel("");
        lblQtyError.setForeground(Color.RED);
        lblQtyError.setBounds(33, 275, 461, 20);
        contentPane.add(lblQtyError);

        // Add Button
        JButton btnAdd = new JButton("Add");
        btnAdd.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		String name = txtName.getText().trim();
        	    String category = (String) cmbCategory.getSelectedItem();
        	    String description = txtDescription.getText().trim();
        	    String costStr = txtCost.getText().trim();
        	    int quantity = (Integer) spnQty.getValue();
        	    
        	    Validation val = new Validation();
        	    lblNameError.setText(val.validateProductName(name));
        	    lblDescriptionError.setText(val.validateDescription(description));
        	    lblCostError.setText(val.validateCost(costStr));
        	    
        	    
        	    if (val.isValid()) {
        	    	Product pObj = new Product(name, category, description, Integer.parseInt(costStr),quantity);
             	    SqlCode.addProduct(pObj);
             	    JOptionPane.showMessageDialog(null, "Product had been added.");
             	
        	    }
        	   
        	}
        });
        btnAdd.setFont(btnAdd.getFont().deriveFont(14f));
        btnAdd.setBounds(150, 310, 100, 30);
        contentPane.add(btnAdd);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new ProductScreen().setVisible(true);
        		dispose();
        	}
        });
        btnBack.setFont(btnBack.getFont().deriveFont(14f));
        btnBack.setBounds(300, 310, 100, 30);
        contentPane.add(btnBack);
    }
}
	