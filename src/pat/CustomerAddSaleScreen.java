package pat;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.Vector;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomerAddSaleScreen.
 */
public class CustomerAddSaleScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The table cart. */
    private JTable tblCart;
    
    /** The cmb products. */
    private JComboBox<String> cmbProducts;
    
    /** The lbl total. */
    private JLabel lblTotal;
    
    /** The spn qty. */
    private JSpinner spnQty;
    
    /** The table model. */
    private DefaultTableModel tableModel;
    
    /** The cart total. */
    public static double cartTotal = 0;

   

    /**
     * The main method.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CustomerAddSaleScreen frame = new CustomerAddSaleScreen();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }


    /**
     * Instantiates a new customer add sale screen.
     */
    public CustomerAddSaleScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 500);
        contentPane = new JPanel();
        contentPane.setBackground(Color.decode("#035afc"));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblHeading = new JLabel("Customer Shopping Cart");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
        lblHeading.setBounds(320, 10, 300, 30);
        contentPane.add(lblHeading);

        // Product ComboBox
        cmbProducts = new JComboBox<>();
        cmbProducts.setBounds(50, 60, 300, 25);
        contentPane.add(cmbProducts);
        
        ProductArray products = new ProductArray();
        products.fillComboBoxWithProducts(cmbProducts);

        // Quantity Spinner
        spnQty = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        spnQty.setBounds(370, 60, 60, 25);
        contentPane.add(spnQty);


        // Table for Cart
        String[] columns = {"ItemID", "Name", "Cost", "Qty", "Subtotal"};
        tableModel = new DefaultTableModel(columns, 0);
        tblCart = new JTable(tableModel);//tableModel
        JScrollPane scrollPane = new JScrollPane(tblCart);
        scrollPane.setBounds(50, 100, 780, 250);
        contentPane.add(scrollPane);
        
        // Total Label
        lblTotal = new JLabel("");
        lblTotal.setForeground(Color.WHITE);
        lblTotal.setBounds(700, 370, 150, 30);
        contentPane.add(lblTotal);
        lblTotal.setText("Total:");
        
      

        // Add to Cart Button
        JButton btnAdd = new JButton("Add to Cart");
        btnAdd.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		ProductArray products = new ProductArray();
        		int qty = (int) spnQty.getValue();
        		String item = cmbProducts.getSelectedItem().toString();
        		int space = item.indexOf(" ");
        		int productID = Integer.parseInt(item.substring(0, space));
        		boolean found = products.itemInCart(productID, tableModel, qty, lblTotal);
        		if (!found) {
        			if (products.hasEnoughStock(productID, qty)) {
        				Product p = products.getProduct(productID);
        				tableModel.addRow(new Object[] {p.getProdID(),p.getName(), p.getCost(), qty, (qty * p.getCost())});
        				cartTotal += qty * p.getCost();
        				lblTotal.setText("Cart Total: R" + String.format("%.2f", cartTotal));
        			}
        			else {
        				JOptionPane.showMessageDialog(null, "Not enough items in stock.");
        			}
        		}
        		
        	}
        });
        btnAdd.setBounds(450, 60, 130, 25);
        contentPane.add(btnAdd);

        // Remove from Cart Button
        JButton btnRemove = new JButton("Remove From Cart");
        btnRemove.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int row = tblCart.getSelectedRow();
        		if (row == -1) {
        			JOptionPane.showMessageDialog(null, "Select a product to remove.");
        		}
        		else {
        			double subTotal = Double.parseDouble(tblCart.getValueAt(row, 4).toString());
        			cartTotal -= subTotal;
        			lblTotal.setText("Cart Total: R" + String.format("%.2f", cartTotal));
        			tableModel.removeRow(row);
        		}
        	}
        });
        btnRemove.setBounds(50, 370, 160, 30);
        contentPane.add(btnRemove);

        // Confirm Order Button
        JButton btnConfirm = new JButton("Confirm Order");
        btnConfirm.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		if (LoginScreen.currentUser == null) {
        			JOptionPane.showMessageDialog(null, "You need to login to place an order.");
        		}
        		else {
        			SqlCode.addSaleToDatabase(tblCart);
        			JOptionPane.showMessageDialog(null, "New sale added.");
        		}
        		
        	
        	}
        });
        btnConfirm.setBounds(220, 370, 160, 30);
        contentPane.add(btnConfirm);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new CustomerOrderScreen().setVisible(true);
        		dispose();
        	}
        });
        btnBack.setBounds(390, 370, 120, 30);
        contentPane.add(btnBack);        
    }
    
    
    

   
}