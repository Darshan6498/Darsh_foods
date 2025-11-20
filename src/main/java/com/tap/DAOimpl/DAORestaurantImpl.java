package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.util.DBConnections;





public class DAORestaurantImpl implements RestaurantDAO{
	
	 private static final String INSERT_RESTAURANT = "INSERT INTO restaurant (name, address, phone, rating, eta, adminuserid, imagepath) VALUES (?, ?, ?, ?, ?, ?, ?)";
	    private static final String SELECT_RESTAURANT_BY_ID = "SELECT * FROM restaurant WHERE restaurantid = ?";
	    private static final String SELECT_ALL_RESTAURANTS = "SELECT * FROM `restaurant` ";
	    private static final String UPDATE_RESTAURANT = "UPDATE restaurant SET name=?, address=?, phone=?, rating=?, eta=?, adminuserid=?, imagepath=? WHERE restaurantid = ?";
	    private static final String DELETE_RESTAURANT = "DELETE FROM restaurant WHERE restaurantid = ?";

	    @Override
	    public void addRestaurant(Restaurant restaurant) {
	        try (Connection connection = DBConnections.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_RESTAURANT)) {
	            
	            preparedStatement.setString(1, restaurant.getName());
	            preparedStatement.setString(2, restaurant.getAddress());
	            preparedStatement.setString(3, restaurant.getPhone());
	            preparedStatement.setDouble(4, restaurant.getRating());
	            preparedStatement.setString(5, restaurant.getEta());
	            preparedStatement.setInt(6, restaurant.getAdminUserId());
	            preparedStatement.setString(7, restaurant.getImagePath());
	            
	            preparedStatement.executeUpdate();
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public Restaurant getRestaurant(int restaurantId) {
	        Restaurant restaurant = null;
	        try (Connection connection = DBConnections.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_RESTAURANT_BY_ID)) {
	            
	            preparedStatement.setInt(1, restaurantId);
	            ResultSet rs = preparedStatement.executeQuery();
	            
	            if (rs.next()) {
	                String name = rs.getString("name");
	                String address = rs.getString("address");
	                String phone = rs.getString("phone");
	                double rating = rs.getDouble("rating");
	                String eta = rs.getString("eta");
	                int adminUserId = rs.getInt("adminuserid");
	                String imagePath = rs.getString("imagepath");
	                
	                restaurant = new Restaurant(restaurantId, name, address, phone, rating, eta, adminUserId, imagePath);
	            }
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return restaurant;
	    }

	    @Override
	    public List<Restaurant> getAllRestaurants() {
	        List<Restaurant> restaurants = new ArrayList<Restaurant>();
	        try (Connection connection = DBConnections.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_RESTAURANTS)) {
	            
	            ResultSet rs = preparedStatement.executeQuery();
	            
	            while (rs.next()) {
	                int restaurantId = rs.getInt("restaurantid");
	                String name = rs.getString("name");
	                String address = rs.getString("address");
	                String phone = rs.getString("phone");
	                double rating = rs.getDouble("rating");
	                String eta = rs.getString("eta");
	                int adminUserId = rs.getInt("adminuserid");
	                String imagePath = rs.getString("imagepath");
	                
	                restaurants.add(new Restaurant(restaurantId, name, address, phone, rating, eta, adminUserId, imagePath));
	            }
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return restaurants;
	    }

	    @Override
	    public void updateRestaurant(Restaurant restaurant) {
	        try (Connection connection = DBConnections.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_RESTAURANT)) {
	            
	            preparedStatement.setString(1, restaurant.getName());
	            preparedStatement.setString(2, restaurant.getAddress());
	            preparedStatement.setString(3, restaurant.getPhone());
	            preparedStatement.setDouble(4, restaurant.getRating());
	            preparedStatement.setString(5, restaurant.getEta());
	            preparedStatement.setInt(6, restaurant.getAdminUserId());
	            preparedStatement.setString(7, restaurant.getImagePath());
	            preparedStatement.setInt(8, restaurant.getRestaurantId()); // For the WHERE clause
	            
	            preparedStatement.executeUpdate();
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void deleteRestaurant(int restaurantId) {
	    	 try (Connection connection = DBConnections.getConnection();
	                 PreparedStatement preparedStatement = connection.prepareStatement(DELETE_RESTAURANT)) {
	    		 
	    		 
	    		  preparedStatement.setInt(1, restaurantId);
	              preparedStatement.executeUpdate();


	    	} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    	
	    }


}
