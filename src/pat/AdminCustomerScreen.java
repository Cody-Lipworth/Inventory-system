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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class AdminCustomerScreen.
 */
public class AdminCustomerScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt search. */
    private JTextField txtSearch;
    
    /** The table customers. */
    private JTable tblCustomers;

    /**
     * Launch the application.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AdminCustomerScreen frame = new AdminCustomerScreen();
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
    public AdminCustomerScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 400);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        contentPane.setBackground(Color.decode("#035afc"));
        setContentPane(contentPane);

        // Heading Label
        JLabel lblHeading = new JLabel("Customer List");
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(lblHeading.getFont().deriveFont(18f));
        lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
        lblHeading.setBounds(200, 10, 200, 30);
        contentPane.add(lblHeading);

       
        // Table Model
        UserArray users = new UserArray();
        String[] columns = {"UserID", "Email", "Firstname", "Surname"};
        DefaultTableModel tableModel = new DefaultTableModel(users.getUserData(), columns); 
        
        // JTable
        tblCustomers = new JTable(tableModel);//tableModel
        tblCustomers.setFont(tblCustomers.getFont().deriveFont(14f));
        
        // ScrollPane for Table
        JScrollPane scrollPane = new JScrollPane(tblCustomers);
        scrollPane.setBounds(50, 90, 500, 200);
        contentPane.add(scrollPane);
        
        // Search TextField
        txtSearch = new JTextField();
        txtSearch.addKeyListener(new KeyAdapter() {
        	public void keyReleased(KeyEvent e) {
        		String key = txtSearch.getText();
        		searchTable(key, tblCustomers);
        	}
        });
        txtSearch.setBounds(50, 50, 300, 25);
        contentPane.add(txtSearch);

        // Edit Customer Button
        JButton btnEdit = new JButton("Edit Customer");
        btnEdit.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int row = tblCustomers.getSelectedRow();
        		if (row == -1) {
        			JOptionPane.showMessageDialog(null,"Select a customer to edit.");
        		}
        		else {
        			int userID = Integer.parseInt(tblCustomers.getValueAt(row, 0).toString());
        			UserArray users = new UserArray();
        			User selectedUser = users.getUser(userID);
        			new AdminEditCustomerScreen(selectedUser).setVisible(true);
        			dispose();
        			
        		}
        		
        	}
        });
        btnEdit.setFont(btnEdit.getFont().deriveFont(14f));
        btnEdit.setBounds(50, 310, 140, 30);
        contentPane.add(btnEdit);

        // Delete Customer Button
        JButton btnDelete = new JButton("Delete Customer");
        btnDelete.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		int row = tblCustomers.getSelectedRow();
        		if (row == -1) {
        			JOptionPane.showMessageDialog(null,"Select a customer to delete.");
        		}
        		else {
        			int userID = Integer.parseInt(tblCustomers.getValueAt(row, 0).toString());
        			int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this customer?");
        			if (confirm == JOptionPane.YES_OPTION) {
        				SqlCode.deleteUser(userID);
        				tableModel.removeRow(row);
        			}
        			
        		}
        	}
        });
        btnDelete.setFont(btnDelete.getFont().deriveFont(14f));
        btnDelete.setBounds(210, 310, 160, 30);
        contentPane.add(btnDelete);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		new AdminMainScreen().setVisible(true);
        		dispose();
        	}
        });
        btnBack.setFont(btnBack.getFont().deriveFont(14f));
        btnBack.setBounds(390, 310, 100, 30);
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
