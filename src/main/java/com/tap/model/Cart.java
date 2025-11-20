package com.tap.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	
	
	 private Map<Integer, CartItem> items;

	    public Cart() {
	        this.items = new HashMap<>();
	    }

	    public Map<Integer, CartItem> getItems() {
	        return items;
	    }

	    public void addItemtoCart(CartItem item) {
	        int itemId = item.getId();
	        if (items.containsKey(itemId)) {
	            // If item already exists, update its quantity
	            CartItem existingItem = items.get(itemId);
	            existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());
	        } else {
	            // Otherwise, add the new item to the cart
	            items.put(itemId, item);
	        }
	    }

	    public void updateItemtoCart(int itemId, int quantity) {
	        if (items.containsKey(itemId)) {
	            if (quantity > 0) {
	                items.get(itemId).setQuantity(quantity);
	            } else {
	                // If quantity is zero or less, remove the item
	                deleteCartItem(itemId);
	            }
	        }
	    }

	    public void deleteCartItem(int itemId) {
	        items.remove(itemId);
	    }

	    public double getTotal() {
	        return items.values().stream()
	                    .mapToDouble(item -> item.getPrice() * item.getQuantity())
	                    .sum();
	    }

	    public void clearCart() {
	        items.clear();
	    }

}
