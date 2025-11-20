package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrdersDAO;
import com.tap.model.Order;
import com.tap.util.DBConnections;

public class DAOOrdersImpl implements OrdersDAO{
	
	private static final String ADD_ORDER = "INSERT INTO `order` (userid, restaurantid, orderdate, totalamount, status, paymentmod) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String GET_ORDER_BY_ID = "SELECT * FROM `order` WHERE orderid = ?";
    private static final String GET_ORDERS_BY_USER_ID = "SELECT * FROM `order` WHERE userid = ?";
    private static final String GET_ALL_ORDERS = "SELECT * FROM `order`";
    private static final String UPDATE_ORDER = "UPDATE `order` SET userid=?, restaurantid=?, orderdate=?, totalamount=?, status=?, paymentmod=? WHERE orderid = ?";
    private static final String DELETE_ORDER = "DELETE FROM `order` WHERE orderid = ?";

    @Override
    public int addOrder(Order order) {
    	int orderId = 0;
        try (Connection con = DBConnections.getConnection();
             PreparedStatement ps = con.prepareStatement(ADD_ORDER, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setTimestamp(3, order.getOrderDate());
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getStatus());
            ps.setString(6, order.getPaymentMode());
            
            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        orderId = rs.getInt(1);
                    }
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orderId;
    }

    @Override
    public Order getOrder(int orderId) {
        Order order = null;
        try (Connection con = DBConnections.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ORDER_BY_ID)) {
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                order = new Order(rs.getInt("orderid"), rs.getInt("userid"), rs.getInt("restaurantid"), rs.getTimestamp("orderdate"), rs.getDouble("totalamount"), rs.getString("status"), rs.getString("paymentmod"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return order;
    }

    @Override
    public List<Order> getOrdersByUserId(int userId) {
        List<Order> orders = new ArrayList<>();
        try (Connection con = DBConnections.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ORDERS_BY_USER_ID)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                orders.add(new Order(rs.getInt("orderid"), rs.getInt("userid"), rs.getInt("restaurantid"), rs.getTimestamp("orderdate"), rs.getDouble("totalamount"), rs.getString("status"), rs.getString("paymentmod")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
    
    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        try (Connection con = DBConnections.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALL_ORDERS)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                 orders.add(new Order(rs.getInt("orderid"), rs.getInt("userid"), rs.getInt("restaurantid"), rs.getTimestamp("orderdate"), rs.getDouble("totalamount"), rs.getString("status"), rs.getString("paymentmod")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    @Override
    public void updateOrder(Order order) {
        try (Connection con = DBConnections.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_ORDER)) {
            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setTimestamp(3, order.getOrderDate());
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getStatus());
            ps.setString(6, order.getPaymentMode());
            ps.setInt(7, order.getOrderId()); // WHERE clause
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

	@Override
	public void deleteOrder(int orderId) {
		try (Connection con = DBConnections.getConnection();
	             PreparedStatement ps = con.prepareStatement(DELETE_ORDER)) {
			
			ps.setInt(1, orderId);
            ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
