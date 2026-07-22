package pat;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// TODO: Auto-generated Javadoc
/**
 * The Class SaleArray.
 */
public class SaleArray {
    
    /** The s arr. */
    private Sales[] sArr = new Sales[200];
    
    /** The size. */
    private int size = 0;

    /**
     * Instantiates a new sale array.
     */
    public SaleArray() {
        DBConnect db = new DBConnect();
        String sql = "SELECT * FROM Sales";
        ResultSet rs = db.getResults(sql);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        try {
            while (rs.next()) {
                int userID = rs.getInt("UserID");
                int prodID = rs.getInt("ProdID");
                String dateTimeStr = rs.getString("DateTime").substring(0, 16);
                LocalDateTime dateTime = LocalDateTime.parse(dateTimeStr, formatter);
                int quantity = rs.getInt("Quantity");
                boolean collected = rs.getBoolean("Collected");

                Sales obj = new Sales(userID, prodID, dateTime, quantity, collected);
                sArr[size] = obj;
                size++;
            }
            rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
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
     * Gets the sale.
     *
     * @param index the index
     * @return the sale
     */
    public Sales getSale(int index) {
        if (index >= 0 && index < size) {
            return sArr[index];
        }
        return null;
    }

    /**
     * Gets the sale data.
     *
     * @return the sale data
     */
    public String[][] getSaleData() {
        String[][] data = new String[size][7];
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        ProductArray products = new ProductArray();
        UserArray users = new UserArray();

        for (int i = 0; i < size; i++) {
        	Product product = products.getProduct(sArr[i].getProdID());
            User user = users.getUser(sArr[i].getUserID());
            data[i][0] = String.valueOf(sArr[i].getUserID());
            data[i][1] = user.getSurname();
            data[i][2] = String.valueOf(sArr[i].getProdID());
            data[i][3] = product.getName();
            data[i][4] = sArr[i].getDateTime().format(formatter);
            data[i][5] = String.valueOf(sArr[i].getQuantity());
            data[i][6] = sArr[i].isCollected() ? "Yes" : "No";
        }

        return data;
    }
    
    
    /**
     * Gets the sale data for customer.
     *
     * @return the sale data for customer
     */
    public String[][] getSaleDataForCustomer() {
        String[][] data = new String[size][7];
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        ProductArray products = new ProductArray();
        UserArray users = new UserArray();

        for (int i = 0; i < size; i++) {
        	Product product = products.getProduct(sArr[i].getProdID());
            User user = users.getUser(sArr[i].getUserID());
            if (user.getUserID() == LoginScreen.currentUser.getUserID()) {
            	 data[i][0] = String.valueOf(sArr[i].getUserID());
                 data[i][1] = user.getSurname();
                 data[i][2] = String.valueOf(sArr[i].getProdID());
                 data[i][3] = product.getName();
                 data[i][4] = sArr[i].getDateTime().format(formatter);
                 data[i][5] = String.valueOf(sArr[i].getQuantity());
                 data[i][6] = sArr[i].isCollected() ? "Yes" : "No";
            }
           
        }

        return data;
    }

    /**
     * To string.
     *
     * @return the string
     */
    public String toString() {
        String output = "";
        for (int i = 0; i < size; i++) {
            Sales s = sArr[i];
            output += "UserID: " + s.getUserID() +
                      ", ProdID: " + s.getProdID() +
                      ", DateTime: " + s.getDateTime().toString() +
                      ", Quantity: " + s.getQuantity() +
                      ", Collected: " + s.isCollected() + "\n";
        }
        return output;
    }
}