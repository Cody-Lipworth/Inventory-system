package pat;

// TODO: Auto-generated Javadoc
/**
 * The Class Validation.
 */
public class Validation {
	
	/** The is valid. */
	private boolean isValid;
	
	/**
	 * Instantiates a new validation.
	 */
	public Validation() {
		isValid = true;
	}

	/**
	 * Checks if is valid.
	 *
	 * @return true, if is valid
	 */
	public boolean isValid() {
		return isValid;
	}

	/**
	 * Validate product name.
	 *
	 * @param name the name
	 * @return the string
	 */
	public String validateProductName(String name) {
		String message = "";

		if (name.trim().isEmpty()) {
			message = "Product name cannot be empty.";
			isValid = false;
		} else if (Character.isDigit(name.charAt(0))) {
			message = "Product name cannot start with a number.";
			isValid = false;
		} else if (!name.matches("[A-Za-z][A-Za-z0-9 ]{2,}")) {
			message = "Product name must be at least 3 characters and contain only letters and numbers.";
			isValid = false;
		}

		return message;
	}

	/**
	 * Validate description.
	 *
	 * @param desc the desc
	 * @return the string
	 */
	public String validateDescription(String desc) {
		String message = "";

		if (desc.trim().isEmpty()) {
			message = "Description cannot be empty.";
			isValid = false;
		}

		return message;
	}

	/**
	 * Validate cost.
	 *
	 * @param costStr the cost str
	 * @return the string
	 */
	public String validateCost(String costStr) {
	    String message = "";

	    if (costStr.trim().isEmpty()) {
	        message = "Cost must be filled in.";
	        isValid = false;
	    } else {
	        try {
	            double cost = Double.parseDouble(costStr);
	            if (cost < 0) {
	                message = "Cost cannot be negative.";
	                isValid = false;
	            }
	        } catch (NumberFormatException e) {
	            message = "Cost must be a number.";
	            isValid = false;
	        }
	    }

	    return message;
	}
	
	/**
	 * Validate email.
	 *
	 * @param email the email
	 * @return the string
	 */
	public String validateEmail(String email) {
	    String message = "";

	    if (email.trim().isEmpty()) {
	        message = "Email cannot be empty.";
	        isValid = false;
	    } else if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
	        message = "Email format is invalid.";
	        isValid = false;
	    }

	    return message;
	}

	/**
	 * Validate password.
	 *
	 * @param password the password
	 * @return the string
	 */
	public String validatePassword(String password) {
	    String message = "";

	    if (password.trim().isEmpty()) {
	        message = "Password cannot be empty.";
	        isValid = false;
	    } else if (password.length() < 6) {
	        message = "Password must be at least 6 characters.";
	        isValid = false;
	    } else if (!password.matches(".*[A-Z].*")) {
	        message = "Password must contain at least one uppercase letter.";
	        isValid = false;
	    } else if (!password.matches(".*\\d.*")) {
	        message = "Password must contain at least one digit.";
	        isValid = false;
	    }

	    return message;
	}

	/**
	 * Validate name.
	 *
	 * @param name the name
	 * @return the string
	 */
	public String validateName(String name) {
	    String message = "";

	    if (name.trim().isEmpty()) {
	        message = "Cannot be empty.";
	        isValid = false;
	    } else if (!name.matches("^[A-Za-z]{2,}$")) {
	        message = "Must contain only letters and be at least 2 characters.";
	        isValid = false;
	    }

	    return message;
	}
	
}







