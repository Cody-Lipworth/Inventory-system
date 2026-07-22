package pat;

import java.awt.Color;
import java.awt.EventQueue;
import java.util.Vector;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomerViewProductsScreen.
 */
public class CustomerViewProductsScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt search. */
    private JTextField txtSearch;
    
    /** The table products. */
    private JTable tblProducts;
	
	/** The columns. */
	private Vector<?> columns;

    /**
     * The main method.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CustomerViewProductsScreen frame = new CustomerViewProductsScreen();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Instantiates a new customer view products screen.
     */
    public CustomerViewProductsScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);
        contentPane = new JPanel();
        contentPane.setBackground(Color.decode("#035afc"));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        // Heading label
        JLabel lblHeading = new JLabel("View Products");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
        lblHeading.setBounds(210, 10, 180, 30);
        contentPane.add(lblHeading);

        // Search label and text field
        JLabel lblSearch = new JLabel("Search:");
        lblSearch.setForeground(Color.WHITE);
        lblSearch.setBounds(40, 60, 60, 25);
        contentPane.add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.addKeyListener(new KeyAdapter() {
        	@Override
        	public void keyReleased(KeyEvent e) {
        		String key= txtSearch.getText();
        		searchTable(key, tblProducts);
        	}
        });
        txtSearch.setBounds(100, 60, 200, 25);
        contentPane.add(txtSearch);
        
        ProductArray products = new ProductArray();
        
        // Table columns
        String[] columns = {"ID", "Name", "Category"};
        Object[][] data = products.getProductData();
        DefaultTableModel tableModel = new DefaultTableModel(data, columns);

        // Table and scroll pane
        tblProducts = new JTable(tableModel);//tableModel
        JScrollPane scrollPane = new JScrollPane(tblProducts);
        scrollPane.setBounds(40, 100, 500, 180);
        contentPane.add(scrollPane);

        // Back button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new CustomerMainScreen().setVisible(true);
        		dispose();
        	}
        });
        btnBack.setBounds(150, 300, 100, 30);
        contentPane.add(btnBack);

        // View More Info button
        JButton btnMoreInfo = new JButton("View More Info");
        btnMoreInfo.addActionListener(new ActionListener() {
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
        btnMoreInfo.setBounds(300, 300, 150, 30);
        contentPane.add(btnMoreInfo);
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