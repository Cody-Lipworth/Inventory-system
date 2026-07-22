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
import javax.swing.table.TableRowSorter;

import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomerOrderScreen.
 */
public class CustomerOrderScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt search. */
    private JTextField txtSearch;
    
    /** The table orders. */
    private JTable tblOrders;

    /**
     * Launch the application.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CustomerOrderScreen frame = new CustomerOrderScreen();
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
    public CustomerOrderScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#035afc"));
        setContentPane(contentPane);

        // Heading Label
        JLabel lblHeading = new JLabel("Order List");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
        lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
        lblHeading.setBounds(250, 10, 200, 30);
        contentPane.add(lblHeading);

        // Search TextField
        txtSearch = new JTextField();
        txtSearch.addKeyListener(new KeyAdapter() {
        	@Override
        	public void keyReleased(KeyEvent e) {
        		String key = txtSearch.getText();
        		searchTable(key, tblOrders);
        	}
        });
        txtSearch.setBounds(50, 52, 400, 25);
        contentPane.add(txtSearch);
        
        SaleArray sales = new SaleArray();

        // Table Model
        String[] columns = {"UserID", "Customer", "ProductID", "Product", "Date", "Qty", "Collected"};
        DefaultTableModel tableModel = new DefaultTableModel(sales.getSaleDataForCustomer(), columns);
        
        // JTable
        tblOrders = new JTable(tableModel);//tableModel
        tblOrders.setFont(tblOrders.getFont().deriveFont(14f));

        // ScrollPane for Table
        JScrollPane scrollPane = new JScrollPane(tblOrders);
        scrollPane.setBounds(50, 90, 600, 200);
        contentPane.add(scrollPane);

        // Cancel Order Button
        JButton btnCancelOrder = new JButton("Cancel Order");
        btnCancelOrder.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int row = tblOrders.getSelectedRow();
        		if (row == -1) {
        			JOptionPane.showMessageDialog(null, "Select an order to delete.");
        		}
        		else {
        			int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this sale?");
        			if (confirm == JOptionPane.YES_OPTION) {
        				int userID = Integer.parseInt(tblOrders.getValueAt(row, 0).toString());
        				int productID = Integer.parseInt(tblOrders.getValueAt(row, 2).toString());
        				LocalDateTime dt = LocalDateTime.parse(tblOrders.getValueAt(row, 4).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        				SqlCode.deleteSale(userID, productID, dt);
        				tableModel.removeRow(row);
        			}
        		}
        	}
        });
        btnCancelOrder.setFont(btnCancelOrder.getFont().deriveFont(14f));
        btnCancelOrder.setBounds(200, 310, 140, 30);
        contentPane.add(btnCancelOrder);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new CustomerMainScreen().setVisible(true);
        		dispose();
        	}
        });
        btnBack.setFont(btnBack.getFont().deriveFont(14f));
        btnBack.setBounds(370, 310, 100, 30);
        contentPane.add(btnBack);
        
        JButton btnMakeOrder = new JButton("New Order");
        btnMakeOrder.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new CustomerAddSaleScreen().setVisible(true);
        		dispose();
        	}
        });
        btnMakeOrder.setFont(btnMakeOrder.getFont().deriveFont(14f));
        btnMakeOrder.setBounds(48, 310, 140, 30);
        contentPane.add(btnMakeOrder);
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
