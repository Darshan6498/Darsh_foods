package com.tap.dao;

import java.util.List;

import com.tap.model.Order;

public interface OrdersDAO {

	int addOrder(Order order); // Changed return type from void to int

    Order getOrder(int orderId);

    List<Order> getOrdersByUserId(int userId);
    
    List<Order> getAllOrders();

    void updateOrder(Order order);

    void deleteOrder(int orderId);
}
