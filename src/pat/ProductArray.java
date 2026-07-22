package pat;

import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

// TODO: Auto-generated Javadoc
/**
 * The Class ProductArray.
 */
public class ProductArray {

    /** The p arr. */
    private Product[] pArr = new Product[100];
    
    /** The size. */
    private int size = 0;

    /**
     * Instantiates a new product array.
     */
    public ProductArray() {
        DBConnect db = new DBConnect();
        String sql = "SELECT * FROM Products";
        ResultSet rs = db.getResults(sql);
        try {
            while (rs.next()) {
                int prodID = rs.getInt(1);
                String name = rs.getString(2);
                String category = rs.getString(3);
                String description = rs.getString(4);
                int cost = rs.getInt(5);
                int quantity = rs.getInt(6);
                Product obj = new Product(prodID, name, category, description, cost, quantity);
                pArr[size] = obj;
                size++;
            }
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * To string.
     *
     * @return the string
     */
    public String toString() {
        String output = "";
        for (int i = 0; i < size; i++) {
            output += pArr[i].toString() + "\n";
        }
        return output;
    }

    /**
     * Gets the product.
     *
     * @param id the id
     * @return the product
     */
    public Product getProduct(int id) {
        Product obj = null;

        for (int i = 0; i < size; i++) {
            if (pArr[i].getProdID() == id) {
                obj = pArr[i];
            }
        }

        return obj;
    }

    /**
     * Gets the product data.
     *
     * @return the product data
     */
    public String[][] getProductData() {
        String[][] data = new String[size][3];

        for (int i = 0; i < size; i++) {
            data[i][0] = String.valueOf(pArr[i].getProdID());
            data[i][1] = pArr[i].getName();
            data[i][2] = pArr[i].getCategory();
        }

        return data;
    }
 

    /**
     * Fill combo box with products.
     *
     * @param comboBox the combo box
     */
    public void fillComboBoxWithProducts(JComboBox<String> comboBox) {
        comboBox.removeAllItems(); 
        for (int i = 0; i < size; i++) {
            String item = pArr[i].getProdID() + " - " + pArr[i].getName();
            comboBox.addItem(item);
        }
    }
    
    /**
     * Item in cart.
     *
     * @param productID the product ID
     * @param tableModel the table model
     * @param qty the qty
     * @param lblTotal the lbl total
     * @return true, if successful
     */
    public boolean itemInCart(int productID, DefaultTableModel tableModel, int qty, JLabel lblTotal) {
    	boolean found = false;
    	ProductArray products = new ProductArray();
    	
    	
    	for (int i = 0; i < tableModel.getRowCount();i++) {
    		
    		int id = Integer.parseInt(tableModel.getValueAt(i, 0).toString());
    		if (id == productID) {
    			found = true;
    			int qtyFromTable = Integer.parseInt(tableModel.getValueAt(i, 3).toString());
    			int totalQty = qtyFromTable + qty;
    			if (products.hasEnoughStock(productID, totalQty)) {
    				double itemCost = Double.parseDouble(tableModel.getValueAt(i, 2).toString());
        			double subTotal = Double.parseDouble(tableModel.getValueAt(i, 4).toString());
        			double addedCost = qty * itemCost;
        			subTotal += addedCost;
        			tableModel.setValueAt(subTotal, i, 4);
        			String labelText = lblTotal.getText();
        			labelText = labelText.replaceAll(",", ".");
        			int rpos = labelText.indexOf("R");
        		
        			double lableTotal = Double.parseDouble(labelText.substring(rpos+1));
        			lableTotal += addedCost;
        			lblTotal.setText("Cart Total: R" + String.format("%.2f", lableTotal));
        			CustomerAddSaleScreen.cartTotal = lableTotal;
        			
        			qtyFromTable += qty;
        			tableModel.setValueAt(qtyFromTable, i, 3);
    			}
    			else {
    				JOptionPane.showMessageDialog(null,"Not enough stock for this items.");
    			}
    			
    			
    		}
    	}
    	
    	return found;
    }
    
    
    /**
     * Checks for enough stock.
     *
     * @param prodID the prod ID
     * @param qtyOrdered the qty ordered
     * @return true, if successful
     */
    public boolean hasEnoughStock(int prodID, int qtyOrdered) {
    	boolean enough = true;
    	
    	for (int i = 0; i < size;i++) {
    		if (pArr[i].getProdID() == prodID && pArr[i].getQuantity() < qtyOrdered) {
    			enough = false;
    		}
    	}
    	
    	return enough;
    	
    }

	/**
	 * Format product details.
	 *
	 * @param p the p
	 * @return the string
	 */
	String formatProductDetails(Product p) {
		return "Name:      " + p.getName() + "\n" +
		       "Category:  " + p.getCategory() + "\n" +
		       "Cost:      R" + p.getCost() + "\n" +
		       "Quantity:  " + p.getQuantity() + "\n\n" +
		       "Description:\n" + p.getDescription();
	}

}
























