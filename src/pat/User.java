package pat;

// TODO: Auto-generated Javadoc
/**
 * The Class User.
 */
public class User {
	
	/** The user ID. */
	private int userID;
	
	/** The email. */
	private String email;
	
	/** The password. */
	private String password;
	
	/** The first name. */
	private String firstName;
	
	/** The surname. */
	private String surname;
	
	/** The role. */
	private String role;

	/**
	 * Instantiates a new user.
	 *
	 * @param userID the user ID
	 * @param email the email
	 * @param password the password
	 * @param firstName the first name
	 * @param surname the surname
	 * @param role the role
	 */
	public User(int userID, String email, String password, String firstName, String surname, String role) {
		this.userID = userID;
		this.email = email;
		this.password = password;
		this.firstName = firstName;
		this.surname = surname;
		this.role = role;
	}
	
	

	/**
	 * Instantiates a new user.
	 *
	 * @param email the email
	 * @param password the password
	 * @param firstName the first name
	 * @param surname the surname
	 */
	public User(String email, String password, String firstName, String surname) {
		this.email = email;
		this.password = password;
		this.firstName = firstName;
		this.surname = surname;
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
	 * Gets the email.
	 *
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * Sets the email.
	 *
	 * @param email the new email
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Gets the password.
	 *
	 * @return the password
	 */
	public String getPassword() {
		return password;
	}

	/**
	 * Sets the password.
	 *
	 * @param password the new password
	 */
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * Gets the first name.
	 *
	 * @return the first name
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * Sets the first name.
	 *
	 * @param firstName the new first name
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * Gets the surname.
	 *
	 * @return the surname
	 */
	public String getSurname() {
		return surname;
	}

	/**
	 * Sets the surname.
	 *
	 * @param surname the new surname
	 */
	public void setSurname(String surname) {
		this.surname = surname;
	}

	/**
	 * Gets the role.
	 *
	 * @return the role
	 */
	public String getRole() {
		return role;
	}

	/**
	 * Sets the role.
	 *
	 * @param role the new role
	 */
	public void setRole(String role) {
		this.role = role;
	}

	/**
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString() {
		return "User [userID=" + userID + ", email=" + email + ", password=" + password + ", firstName=" + firstName
				+ ", surname=" + surname + ", role=" + role + "]";
	}
	
	

}
