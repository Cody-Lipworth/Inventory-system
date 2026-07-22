package pat;

// TODO: Auto-generated Javadoc
/**
 * The Class Product.
 */
public class Product {
	
	/** The prod ID. */
	private int prodID;
	
	/** The name. */
	private String name;
	
	/** The category. */
	private String category;
	
	/** The description. */
	private String description;
	
	/** The cost. */
	private int cost;
	
	/** The quantity. */
	private int quantity;
	
	/**
	 * Instantiates a new product.
	 *
	 * @param prodID the prod ID
	 * @param name the name
	 * @param category the category
	 * @param description the description
	 * @param cost the cost
	 * @param quantity the quantity
	 */
	public Product(int prodID, String name, String category, String description, int cost, int quantity) {
		
		this.prodID = prodID;
		this.name = name;
		this.category = category;
		this.description = description;
		this.cost = cost;
		this.quantity = quantity;	
	}
	
	
	
	/**
	 * Instantiates a new product.
	 *
	 * @param name the name
	 * @param category the category
	 * @param description the description
	 * @param cost the cost
	 * @param quantity the quantity
	 */
	public Product(String name, String category, String description, int cost, int quantity) {
		this.name = name;
		this.category = category;
		this.description = description;
		this.cost = cost;
		this.quantity = quantity;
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
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Sets the name.
	 *
	 * @param name the new name
	 */
	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * Gets the category.
	 *
	 * @return the category
	 */
	public String getCategory() {
		return category;
	}
	
	/**
	 * Sets the category.
	 *
	 * @param category the new category
	 */
	public void setCategory(String category) {
		this.category = category;
	}
	
	/**
	 * Gets the description.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}
	
	/**
	 * Sets the description.
	 *
	 * @param description the new description
	 */
	public void setDescription(String description) {
		this.description = description;
	}
	
	/**
	 * Gets the cost.
	 *
	 * @return the cost
	 */
	public int getCost() {
		return cost;
	}
	
	/**
	 * Sets the cost.
	 *
	 * @param cost the new cost
	 */
	public void setCost(int cost) {
		this.cost = cost;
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
	 * To string.
	 *
	 * @return the string
	 */
	@Override
	public String toString() {
		return "Product [prodID=" + prodID + ", name=" + name + ", category=" + category + ", description="
				+ description + ", cost=" + cost + ", quantity=" + quantity + "]";
	}
	
	
	
	
	
}




