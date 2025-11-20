package com.tap.model;

public class Menu {
	
	   private int menuId;
	    private int restaurantId;
	    private String itemName;
	    private String description;
	    private double price;
	    private String itemImage;

	    public Menu() {
	    }

	    // Constructor for creating a new menu item
	    public Menu(int restaurantId, String itemName, String description, double price, String itemImage) {
	        this.restaurantId = restaurantId;
	        this.itemName = itemName;
	        this.description = description;
	        this.price = price;
	        this.itemImage = itemImage;
	    }

	    // Constructor for retrieving a menu item from the database
	    public Menu(int menuId, int restaurantId, String itemName, String description, double price, String itemImage) {
	        this.menuId = menuId;
	        this.restaurantId = restaurantId;
	        this.itemName = itemName;
	        this.description = description;
	        this.price = price;
	        this.itemImage = itemImage;
	    }

	    // Getters and Setters
	    public int getMenuId() {
	        return menuId;
	    }

	    public void setMenuId(int menuId) {
	        this.menuId = menuId;
	    }

	    public int getRestaurantId() {
	        return restaurantId;
	    }

	    public void setRestaurantId(int restaurantId) {
	        this.restaurantId = restaurantId;
	    }

	    public String getItemName() {
	        return itemName;
	    }

	    public void setItemName(String itemName) {
	        this.itemName = itemName;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setDescription(String description) {
	        this.description = description;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

	    public String getItemImage() {
	        return itemImage;
	    }

	    public void setItemImage(String itemImage) {
	        this.itemImage = itemImage;
	    }

		@Override
		public String toString() {
			return "Menu [menuId=" + menuId + ", restaurantId=" + restaurantId + ", itemName=" + itemName
					+ ", description=" + description + ", price=" + price + "]";
		}

	    
}
