package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemsDAO;
import com.tap.model.OrderItems;
import com.tap.util.DBConnections;


public class DAOOrderItemsImpl implements OrderItemsDAO{

	 private static final String ADD_ORDER_ITEM = "INSERT INTO orderitem (orderid, menuid, quantity, totalprice) VALUES (?, ?, ?, ?)";
	    private static final String GET_ORDER_ITEM_BY_ID = "SELECT * FROM orderitem WHERE orderitemid = ?";
	    private static final String GET_ITEMS_BY_ORDER_ID = "SELECT * FROM orderitem WHERE orderid = ?";
	    private static final String UPDATE_ORDER_ITEM = "UPDATE orderitem SET orderid = ?, menuid = ?, quantity = ?, totalprice = ? WHERE orderitemid = ?";
	    private static final String DELETE_ORDER_ITEM = "DELETE FROM orderitem WHERE orderitemid = ?";

	    @Override
	    public void addOrderItem(OrderItems orderItem) {
	        try (Connection connection = DBConnections.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(ADD_ORDER_ITEM)) {

	            preparedStatement.setInt(1, orderItem.getOrderId());
	            preparedStatement.setInt(2, orderItem.getMenuId());
	            preparedStatement.setInt(3, orderItem.getQuantity());
	            preparedStatement.setDouble(4, orderItem.getTotalPrice());
	            preparedStatement.executeUpdate();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public OrderItems getOrderItem(int orderItemId) {
	        OrderItems orderItem = null;
	        try (Connection connection = DBConnections.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(GET_ORDER_ITEM_BY_ID)) {

	            preparedStatement.setInt(1, orderItemId);
	            ResultSet rs = preparedStatement.executeQuery();

	            if (rs.next()) {
	                orderItem = new OrderItems(
	                    rs.getInt("orderitemid"),
	                    rs.getInt("orderid"),
	                    rs.getInt("menuid"),
	                    rs.getInt("quantity"),
	                    rs.getDouble("totalprice")
	                );
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return orderItem;
	    }

	    @Override
	    public List<OrderItems> getOrderItemsByOrderId(int orderId) {
	        List<OrderItems> orderItems = new ArrayList<>();
	        try (Connection connection = DBConnections.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(GET_ITEMS_BY_ORDER_ID)) {

	            preparedStatement.setInt(1, orderId);
	            ResultSet rs = preparedStatement.executeQuery();

	            while (rs.next()) {
	                OrderItems orderItem = new OrderItems(
	                    rs.getInt("orderitemid"),
	                    rs.getInt("orderid"),
	                    rs.getInt("menuid"),
	                    rs.getInt("quantity"),
	                    rs.getDouble("totalprice")
	                );
	                orderItems.add(orderItem);
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return orderItems;
	    }

	    @Override
	    public void updateOrderItem(OrderItems orderItem) {
	        try (Connection connection = DBConnections.getConnection();
	             PreparedStatement preparedStatement = connection.prepareStatement(UPDATE_ORDER_ITEM)) {

	            preparedStatement.setInt(1, orderItem.getOrderId());
	            preparedStatement.setInt(2, orderItem.getMenuId());
	            preparedStatement.setInt(3, orderItem.getQuantity());
	            preparedStatement.setDouble(4, orderItem.getTotalPrice());
	            preparedStatement.setInt(5, orderItem.getOrderItemId()); // For the WHERE clause
	            preparedStatement.executeUpdate();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

		@Override
		public void deleteOrderItem(int orderItemId) {
			 try (Connection connection = DBConnections.getConnection();
		             PreparedStatement preparedStatement = connection.prepareStatement(DELETE_ORDER_ITEM)) {
				 preparedStatement.setInt(1, orderItemId);
		            preparedStatement.executeUpdate();

				 
			 } catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}

	    

	
	
}
