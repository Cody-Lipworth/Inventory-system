package pat;

import java.sql.ResultSet;
import java.sql.SQLException;

// TODO: Auto-generated Javadoc
/**
 * The Class UserArray.
 */
public class UserArray {
	
	/** The u arr. */
	private User [] uArr = new User[100];
	
	/** The size. */
	private int size = 0;
	
	/**
	 * Instantiates a new user array.
	 */
	public UserArray() {
		DBConnect db = new DBConnect();
		String sql = "SELECT * FROM Users";
		ResultSet rs = db.getResults(sql);
		try {
			while (rs.next()) {
				int userID = rs.getInt(1);
				String email = rs.getString(2);
				String password = rs.getString(3);
				String firstName = rs.getString(4);
				String surname = rs.getString(5);
				String role = rs.getString(6);
				User obj = new User(userID, email, password, firstName, surname, role);
				uArr[size]= obj;
				size++;
			}
			rs.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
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
		for (int i = 0; i < size;i++) {
			output += uArr[i].toString() + "\n";
		}
		return output;
	}
	
	/**
	 * Gets the user.
	 *
	 * @param id the id
	 * @return the user
	 */
	public User getUser(int id) {
		User obj = null;
		
		for (int i = 0; i < size;i++) {
			if (uArr[i].getUserID()==id) {
				obj = uArr[i];
			}
		}
		
		return obj;
	}
	
	
	
	/**
	 * Gets the user.
	 *
	 * @param email the email
	 * @param password the password
	 * @return the user
	 */
	public User getUser(String email, String password) {
		User obj = null;
		
		for (int i = 0; i < size;i++) {
			if (uArr[i].getEmail().equals(email) && uArr[i].getPassword().equals(password)) {
				obj = uArr[i];
			}
		}
		
		return obj;
	}
	
	/**
	 * Gets the user data.
	 *
	 * @return the user data
	 */
	public String[][] getUserData() {
	    int customerCount = 0;
	    for (int i = 0; i < size; i++) {
	        if (uArr[i].getRole().equalsIgnoreCase("Customer")) {
	            customerCount++;
	        }
	    }
	    
	    String[][] data = new String[customerCount][4];
	    
	    int row = 0;
	    for (int i = 0; i < size; i++) {
	        if (uArr[i].getRole().equalsIgnoreCase("Customer")) {
	            data[row][0] = String.valueOf(uArr[i].getUserID());
	            data[row][1] = uArr[i].getEmail();
	            data[row][2] = uArr[i].getFirstName();
	            data[row][3] = uArr[i].getSurname();
	            row++;
	        }
	    }
	    
	    return data;
	}

	/**
	 * Gets the size.
	 *
	 * @return the size
	 */
	public int getSize() {
		return size;
	}
	
	/**
	 * Gets the user at.
	 *
	 * @param index the index
	 * @return the user at
	 */
	public User getUserAt(int index) {
	    if (index >= 0 && index < size) {
	        return uArr[index];
	    }
	    return null;
	}
	
	

}



















