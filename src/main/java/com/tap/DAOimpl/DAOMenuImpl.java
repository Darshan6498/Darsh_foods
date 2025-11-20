package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBConnections;

public class DAOMenuImpl implements MenuDAO{

	 private static final String ADD_MENU = "INSERT INTO menu (restaurantid, itemname, description, price, itemimage) VALUES (?, ?, ?, ?, ?)";
	    private static final String GET_MENU_BY_ID = "SELECT * FROM menu WHERE menuid = ?";
	    private static final String GET_MENUS_BY_RESTAURANT_ID = "SELECT * FROM `menu` WHERE `restaurantid` = ?";
	    private static final String GET_ALL_MENUS = "SELECT * FROM menu";
	    private static final String UPDATE_MENU = "UPDATE menu SET restaurantid=?, itemname=?, description=?, price=?, itemimage=? WHERE menuid = ?";
	    private static final String DELETE_MENU = "DELETE FROM menu WHERE menuid = ?";

	    @Override
	    public void addMenu(Menu menu) {
	        try (Connection con = DBConnections.getConnection();
	             PreparedStatement ps = con.prepareStatement(ADD_MENU)) {
	            ps.setInt(1, menu.getRestaurantId());
	            ps.setString(2, menu.getItemName());
	            ps.setString(3, menu.getDescription());
	            ps.setDouble(4, menu.getPrice());
	            ps.setString(5, menu.getItemImage());
	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public Menu getMenu(int menuId) {
	        Menu menu = null;
	        try (Connection con = DBConnections.getConnection();
	             PreparedStatement ps = con.prepareStatement(GET_MENU_BY_ID)) {
	            ps.setInt(1, menuId);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                menu = new Menu(rs.getInt("menuid"), rs.getInt("restaurantid"), rs.getString("itemname"), rs.getString("description"), rs.getDouble("price"), rs.getString("itemimage"));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return menu;
	    }
	    
	    @Override
	    public List<Menu> getMenusByRestaurantId(int restaurantId) {
	        List<Menu> menus = new ArrayList<>();
	        try (Connection con = DBConnections.getConnection();
	             PreparedStatement ps = con.prepareStatement(GET_MENUS_BY_RESTAURANT_ID)) {
	            ps.setInt(1, restaurantId);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                menus.add(new Menu(rs.getInt("menuid"), rs.getInt("restaurantid"), rs.getString("itemname"), rs.getString("description"), rs.getDouble("price"), rs.getString("itemimage")));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return menus;
	    }

	    @Override
	    public List<Menu> getAllMenus() {
	        List<Menu> menus = new ArrayList<>();
	        try (Connection con = DBConnections.getConnection();
	             PreparedStatement ps = con.prepareStatement(GET_ALL_MENUS)) {
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                 menus.add(new Menu(rs.getInt("menuid"), rs.getInt("restaurantid"), rs.getString("itemname"), rs.getString("description"), rs.getDouble("price"), rs.getString("itemimage")));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return menus;
	    }

	    @Override
	    public void updateMenu(Menu menu) {
	        try (Connection con = DBConnections.getConnection();
	             PreparedStatement ps = con.prepareStatement(UPDATE_MENU)) {
	            ps.setInt(1, menu.getRestaurantId());
	            ps.setString(2, menu.getItemName());
	            ps.setString(3, menu.getDescription());
	            ps.setDouble(4, menu.getPrice());
	            ps.setString(5, menu.getItemImage());
	            ps.setInt(6, menu.getMenuId()); // WHERE clause
	            ps.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	   @Override
	   public void deleteMenu(int menuId) {
		   try (Connection con = DBConnections.getConnection();
		             PreparedStatement ps = con.prepareStatement(DELETE_MENU)) {
			   ps.setInt(1, menuId);
	            ps.executeUpdate();

			   
		   } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		   
		   
		   
	   }
}
