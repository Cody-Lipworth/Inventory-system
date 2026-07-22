package pat;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// TODO: Auto-generated Javadoc
/**
 * The Class AdminSaleScreen.
 */
public class AdminSaleScreen extends JFrame {

    /** The Constant serialVersionUID. */
    private static final long serialVersionUID = 1L;
    
    /** The content pane. */
    private JPanel contentPane;
    
    /** The tbl sales. */
    private JTable tblSales;
    
    /** The txt search. */
    private JTextField txtSearch;
    
    /**
     * The main method.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    AdminSaleScreen frame = new AdminSaleScreen();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Instantiates a new admin sale screen.
     */
    public AdminSaleScreen() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 950, 500);
        contentPane = new JPanel();
        contentPane.setBackground(Color.decode("#035afc"));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Heading
        JLabel lblHeading = new JLabel("Sales Records");
        lblHeading.setHorizontalAlignment(SwingConstants.CENTER);
        lblHeading.setForeground(Color.WHITE);
        lblHeading.setFont(new Font("Tahoma", Font.BOLD, 20));
        lblHeading.setBounds(320, 10, 300, 30);
        contentPane.add(lblHeading);

        // Search Field
        txtSearch = new JTextField();
        txtSearch.addKeyListener(new KeyAdapter() {
     
        	public void keyReleased(KeyEvent e) {
        		String key = txtSearch.getText();
        		searchTable(key, tblSales);
        	}
        });
        txtSearch.setBounds(172, 63, 300, 25);
        contentPane.add(txtSearch);

        // Table Model
        String[] columns = {"UserID","Customer", "ProductID","Product", "DateTime", "Quantity", "Collected"};
        SaleArray saleArray = new SaleArray();
        DefaultTableModel tableModel = new DefaultTableModel(saleArray.getSaleData(), columns);
        tblSales = new JTable(tableModel);//tableModel
        tblSales.setFont(new Font("Tahoma", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(tblSales);
        scrollPane.setBounds(50, 100, 840, 250);
        contentPane.add(scrollPane);

        // Delete Button
        JButton btnDelete = new JButton("Delete");
        btnDelete.setBounds(200, 370, 100, 30);
        btnDelete.setFont(new Font("Tahoma", Font.PLAIN, 14));
        contentPane.add(btnDelete);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(600, 370, 100, 30);
        btnBack.setFont(new Font("Tahoma", Font.PLAIN, 14));
        contentPane.add(btnBack);
        
        JLabel lblSearch = new JLabel("Search");
        lblSearch.setForeground(Color.WHITE);
        lblSearch.setBounds(60, 64, 100, 25);
        contentPane.add(lblSearch);

        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	new AdminMainScreen().setVisible(true);
                dispose();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int selectedRow = tblSales.getSelectedRow();
                if (selectedRow >= 0) {
                	int confirm = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this product?");
                	if(confirm == JOptionPane.YES_OPTION) {
                    int userID= Integer.parseInt(tblSales.getValueAt(selectedRow, 0).toString());
                    int prodID = Integer.parseInt(tblSales.getValueAt(selectedRow, 2).toString());
                    LocalDateTime dt = LocalDateTime.parse(tblSales.getValueAt(selectedRow, 4).toString(), DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                    
                    ((DefaultTableModel) tblSales.getModel()).removeRow(selectedRow);
                    SqlCode.deleteSale(userID, prodID, dt);
                	}
                } else {
                    JOptionPane.showMessageDialog(null, "Please select a sale to delete.");
                }
            }
        });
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