package pat;

import java.sql.*;

import javax.swing.JOptionPane;

// TODO: Auto-generated Javadoc
/**
 * The Class DBConnect.
 */
public class DBConnect {
	
	/** The conn. */
	private Connection conn = null;

	/**
	 * Instantiates a new DB connect.
	 */
	public DBConnect() {
		String database = "PATDB_Cody.accdb";
		String driver = "jdbc:ucanaccess://" + database;
		try {
			conn = DriverManager.getConnection(driver);
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Error: " + e);
		}
	}

	/**
	 * Update.
	 *
	 * @param sql the sql
	 * @return the string
	 */
	public String update(String sql) {
		String message = "";
		int timeOut = 30;
		try {
			Statement stmt = conn.createStatement();
			try {
				stmt.setQueryTimeout(timeOut);
				stmt.executeUpdate(sql);
			} finally {
				stmt.close();
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(null, "Error: " + e);
			message = "Error";
		}
		return message;
	}

	/**
	 * Gets the results.
	 *
	 * @param sql the sql
	 * @return the results
	 */
	public ResultSet getResults(String sql) {
		ResultSet rs = null;
		try {
			Statement stmt = conn.createStatement();
			rs = stmt.executeQuery(sql);
		} catch (Exception e) {
			System.out.println("Crashing here");
			System.out.println("Error occured: " + e);
		}
		return rs;
	}

	/**
	 * Gets the conn.
	 *
	 * @return the conn
	 */
	public Connection getConn() {
		return conn;
	}
	
	

}
