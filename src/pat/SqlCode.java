package pat;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;

/*
 * made all methods static as do not need to make objects of this class
 */
import java.time.format.DateTimeFormatter;

import javax.swing.JOptionPane;
import javax.swing.JTable;

// TODO: Auto-generated Javadoc
/**
 * The Class SqlCode.
 */
public class SqlCode {
	
	/** The db. */
	private static DBConnect db = new DBConnect();
	
	/**
	 * Change password.
	 *
	 * @param password the password
	 * @param userID the user ID
	 */
	public static void changePassword(String password, int userID) {
		String sql = "UPDATE Users SET Password = '" + password + "' WHERE UserID = " + userID;
		db.update(sql);
	}
	
	/**
	 * Adds the user.
	 *
	 * @param user the user
	 */
	public static void addUser(User user) {
		user.setRole("Customer");
		String sql = "INSERT INTO Users (Email, Password, FirstName, Surname, Role) VALUES ('" 
				+ user.getEmail() + "', '" 
				+ user.getPassword() + "', '" 
				+ user.getFirstName() + "', '" 
				+ user.getSurname() + "', '" 
				+ user.getRole() + "')";
		db.update(sql);
	}
	
	/**
	 * Delete user.
	 *
	 * @param userID the user ID
	 */
	public static void deleteUser(int userID) {
		String sql = "DELETE FROM Users WHERE UserID = " + userID;
		db.update(sql);
	}
	
	/**
	 * Edits the user.
	 *
	 * @param user the user
	 */
	public static void editUser(User user) {
		String sql = "UPDATE Users SET "
				+ "Email = '" + user.getEmail() + "', "
				+ "Password = '" + user.getPassword() + "', "
				+ "FirstName = '" + user.getFirstName() + "', "
				+ "Surname = '" + user.getSurname() + "' "
				+ "WHERE UserID = " + user.getUserID();
		db.update(sql);
	}
	
	// ----------------- Product methods ------------------
	
	/**
	 * Adds the product.
	 *
	 * @param product the product
	 */
	public static void addProduct(Product product) {
		String sql = "INSERT INTO Products (Name, Category, Description, Cost, Quantity) VALUES ('"
				+ product.getName() + "', '"
				+ product.getCategory() + "', '"
				+ product.getDescription() + "', "
				+ product.getCost() + ", "
				+ product.getQuantity() + ")";
		db.update(sql);
	}
	
	/**
	 * Delete product.
	 *
	 * @param prodID the prod ID
	 */
	public static void deleteProduct(int prodID) {
		String sql = "DELETE FROM Products WHERE ProdID = " + prodID;
		db.update(sql);
	}
	
	/**
	 * Edits the product.
	 *
	 * @param product the product
	 */
	public static void editProduct(Product product) {
		String sql = "UPDATE Products SET "
				+ "Name = '" + product.getName() + "', "
				+ "Category = '" + product.getCategory() + "', "
				+ "Description = '" + product.getDescription() + "', "
				+ "Cost = " + product.getCost() + ", "
				+ "Quantity = " + product.getQuantity() + " "
				+ "WHERE ProdID = " + product.getProdID();
		db.update(sql);
	}
	
	/**
	 * Update stock.
	 *
	 * @param productID the product ID
	 * @param qty the qty
	 */
	public static void updateStock(int productID, int qty) {
		ProductArray products = new ProductArray();
		Product p = products.getProduct(productID);
		int newQty = p.getQuantity() - qty;
		String sql = "UPDATE Products SET  Quantity = '" + newQty + "' WHERE ProdID = '" + productID + "'";
		db.update(sql);
		
	}
	
	/**
	 * Delete sale.
	 *
	 * @param userID the user ID
	 * @param prodID the prod ID
	 * @param dateTime the date time
	 */
	public static void deleteSale(int userID, int prodID, LocalDateTime dateTime) {
	    String sql = "DELETE FROM Sales WHERE UserID = ? AND ProdID = ? AND DateTime = ?";
	    
	    try {
	       
	        PreparedStatement pstmt = db.getConn().prepareStatement(sql);

	        pstmt.setInt(1, userID);
	        pstmt.setInt(2, prodID);
	        pstmt.setTimestamp(3, java.sql.Timestamp.valueOf(dateTime));

	        pstmt.executeUpdate();
	        pstmt.close();
	     
	    } catch (SQLException e) {
	        JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
	    }
	}

	    /**
    	 * Edits the sale.
    	 *
    	 * @param sale the sale
    	 */
    	public static void editSale(Sales sale) {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
	        String dateTimeStr = sale.getDateTime().format(formatter);
	        String sql = "UPDATE Sales SET " +
	                     "Quantity = " + sale.getQuantity() + ", " +
	                     "Collected = " + sale.isCollected() + 
	                     " WHERE UserID = " + sale.getUserID() +
	                     " AND ProdID = " + sale.getProdID() +
	                     " AND DateTime = '" + dateTimeStr + "'";
	        db.update(sql);
	    }
	    
	    
	    /**
    	 * Adds the sale to database.
    	 *
    	 * @param tblCart the tbl cart
    	 */
    	public static void addSaleToDatabase(JTable tblCart) {
	    	int numItems = tblCart.getRowCount();
	    	for (int i = 0; i < numItems;i++) {
	    		int itemID = Integer.parseInt(tblCart.getValueAt(i, 0).toString());
	    		int qty = Integer.parseInt(tblCart.getValueAt(i, 3).toString());
	    		LocalDateTime dt = LocalDateTime.now();
	    		int userID = LoginScreen.currentUser.getUserID();
	    		Sales sale = new Sales(userID, itemID, dt,qty,false);
	    		addSale(sale);
	    		updateStock(itemID,qty);
	    	}
	    	
	    }
	    
	    /**
    	 * Adds the sale.
    	 *
    	 * @param sale the sale
    	 */
    	public static void addSale(Sales sale) {
	        String sql = "INSERT INTO Sales (UserID, ProdID, DateTime, Quantity, Collected) VALUES (?, ?, ?, ?, ?)";
	        
	        try {
	          
	            PreparedStatement pstmt = db.getConn().prepareStatement(sql);

	            pstmt.setInt(1, sale.getUserID());
	            pstmt.setInt(2, sale.getProdID());
	            pstmt.setTimestamp(3, java.sql.Timestamp.valueOf(sale.getDateTime()));
	            pstmt.setInt(4, sale.getQuantity());
	            pstmt.setBoolean(5, sale.isCollected());

	            pstmt.executeUpdate();
	            pstmt.close();
	           
	        } catch (SQLException e) {
	            JOptionPane.showMessageDialog(null, "SQL Error: " + e.getMessage());
	        }
	    }
	    
	    
	    
	    
	    
	}






















