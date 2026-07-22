/*
 * 
 */
package pat;

import java.time.LocalDateTime;

// TODO: Auto-generated Javadoc
/**
 * The Class Sales.
 */
public class Sales {

	/** The user ID. */
	private int userID;
	
	/** The prod ID. */
	private int prodID;
	
	/** The date time. */
	private LocalDateTime dateTime;
	
	/** The quantity. */
	private int quantity;
	
	/** The collected. */
	private boolean collected;
	
	/**
	 * Instantiates a new sales.
	 *
	 * @param userID the user ID
	 * @param prodID the prod ID
	 * @param dateTime the date time
	 * @param quantity the quantity
	 * @param collected the collected
	 */
	public Sales(int userID, int prodID, LocalDateTime dateTime, int quantity, boolean collected) {

		this.userID = userID;
		this.prodID = prodID;
		this.dateTime = dateTime;
		this.quantity = quantity;
		this.collected = collected;
	}
	
	/**
	 * Gets the user ID.
	 *
	 * @return the user ID
	 */
	public int getUserID() {
		return userID;
	}
	
	/**
	 * Sets the user ID.
	 *
	 * @param userID the new user ID
	 */
	public void setUserID(int userID) {
		this.userID = userID;
	}
	
	/**
	 * Gets the prod ID.
	 *
	 * @return the prod ID
	 */
	public int getProdID() {
		return prodID;
	}
	
	/**
	 * Sets the prod ID.
	 *
	 * @param prodID the new prod ID
	 */
	public void setProdID(int prodID) {
		this.prodID = prodID;
	}
	
	/**
	 * Gets the date time.
	 *
	 * @return the date time
	 */
	public LocalDateTime getDateTime() {
		return dateTime;
	}
	
	/**
	 * Sets the date time.
	 *
	 * @param dateTime the new date time
	 */
	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}
	
	/**
	 * Gets the quantity.
	 *
	 * @return the quantity
	 */
	public int getQuantity() {
		return quantity;
	}
	
	/**
	 * Sets the quantity.
	 *
	 * @param quantity the new quantity
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	/**
	 * Checks if is collected.
	 *
	 * @return true, if is collected
	 */
	public boolean isCollected() {
		return collected;
	}
	
	/**
	 * Sets the collected.
	 *
	 * @param collected the new collected
	 */
	public void setCollected(boolean collected) {
		this.collected = collected;
	}
	
	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString() {
	    return "Sales [userID=" + userID + ", prodID=" + prodID + ", dateTime=" + dateTime 
	            + ", quantity=" + quantity + ", collected=" + collected + "]";
	}
	
	
	
}
