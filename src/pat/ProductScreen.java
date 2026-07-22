package pat;

import java.awt.Color;
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import javax.swing.table.TableRowSorter;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class ProductScreen.
 */
public class ProductScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt search. */
    private JTextField txtSearch;
    
    /** The tbl products. */
    private JTable tblProducts;

    /**
     * Launch the application.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    ProductScreen frame = new ProductScreen();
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
    public ProductScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 856, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#035afc"));
        setContentPane(contentPane);

        // Heading Label
        JLabel lblHeading = new JLabel("Product List");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
        lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
        lblHeading.setBounds(250, 10, 200, 30);
        contentPane.add(lblHeading);

        ProductArray products = new ProductArray();
        
        // Table Model
        String[] columns = {"ID", "Name","Category"};
        DefaultTableModel tableModel = new DefaultTableModel( products.getProductData(),columns);
        
        // JTable
        tblProducts = new JTable(tableModel);//tableModel
        tblProducts.setFont(tblProducts.getFont().deriveFont(14f));
        
        tblProducts.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
     // Set column widths
        tblProducts.getColumnModel().getColumn(0).setPreferredWidth(50);  
        tblProducts.getColumnModel().getColumn(1).setPreferredWidth(400); 
        tblProducts.getColumnModel().getColumn(2).setPreferredWidth(150); 

        // ScrollPane for Table
        JScrollPane scrollPane = new JScrollPane(tblProducts);
        scrollPane.setBounds(50, 90, 711, 200);
        contentPane.add(scrollPane);
        
     // Search TextField
        txtSearch = new JTextField();
        txtSearch.addKeyListener(new KeyAdapter() {
        	public void keyReleased(KeyEvent e) {
        		String text = txtSearch.getText();
        		searchTable(text, tblProducts);
        	}
        });
        txtSearch.setBounds(50, 50, 400, 25);
        contentPane.add(txtSearch);


        // Add Product Button
        JButton btnAdd = new JButton("Add Product");
        btnAdd.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new AddProductScreen().setVisible(true);
        		dispose();
        	}
        });
        btnAdd.setFont(btnAdd.getFont().deriveFont(14f));
        btnAdd.setBounds(50, 310, 140, 30);
        contentPane.add(btnAdd);

        // Edit Product Button
        JButton btnEdit = new JButton("Edit Product");
        btnEdit.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int row = tblProducts.getSelectedRow();
        		if (row == -1) {
        			JOptionPane.showMessageDialog(null, "Select a product first.");
        		}
        		else {
        			int id = Integer.parseInt(tblProducts.getValueAt(row, 0).toString());
        			Product pObj = products.getProduct(id);
        			new EditProductScreen(pObj).setVisible(true);
        			dispose();
        		}
        	
        	}
        });
        btnEdit.setFont(btnEdit.getFont().deriveFont(14f));
        btnEdit.setBounds(210, 310, 140, 30);
        contentPane.add(btnEdit);

        // Delete Product Button
        JButton btnDelete = new JButton("Delete Product");
        btnDelete.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int row = tblProducts.getSelectedRow();
        		if (row == -1) {
        			JOptionPane.showMessageDialog(null, "Select a product first.");
        		}
        		else {
        			int id = Integer.parseInt(tblProducts.getValueAt(row, 0).toString());
        			int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this item?");
        			if(confirm== JOptionPane.YES_OPTION) {
        				SqlCode.deleteProduct(id);
        				tableModel.removeRow(row);
        			}
        		}
        		
        	}
        });
        btnDelete.setFont(btnDelete.getFont().deriveFont(14f));
        btnDelete.setBounds(370, 310, 140, 30);
        contentPane.add(btnDelete);

        
        JButton btnInfo = new JButton("More Info");
        btnInfo.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int row = tblProducts.getSelectedRow();
        		if (row == -1) {
        			JOptionPane.showMessageDialog(null, "Select a product first.");
        		}
        		else {
        			int id = Integer.parseInt(tblProducts.getValueAt(row, 0).toString());
        			Product pObj = products.getProduct(id);
        			new ProductInfoScreen(pObj).setVisible(true);
        			dispose();
        		}
        	}
        });
        btnInfo.setFont(btnInfo.getFont().deriveFont(14f));
        btnInfo.setBounds(530, 310, 100, 30);
        contentPane.add(btnInfo);
        
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new AdminMainScreen().setVisible(true);
        		dispose();
        	}
        });
        btnBack.setFont(btnBack.getFont().deriveFont(14f));
        btnBack.setBounds(642, 310, 100, 30);
        contentPane.add(btnBack);
    }
    
   	/**
	    * Search table.
	    *
	    * @param searchItem the search item
	    * @param table the table
	    */
	   public void searchTable(String searchItem, JTable table) {
   		TableRowSorter<DefaultTableModel> tr = new TableRowSorter<DefaultTableModel>(
   				(DefaultTableModel) table.getModel());
   		table.setRowSorter(tr);
   		tr.setRowFilter(RowFilter.regexFilter("(?i)" + searchItem));
   	}
}
