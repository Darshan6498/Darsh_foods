package com.tap.dao;

import java.util.List;

import com.tap.model.OrderItems;

public interface OrderItemsDAO {
	
	void addOrderItem(OrderItems orderItem);

    OrderItems getOrderItem(int orderItemId);

    List<OrderItems> getOrderItemsByOrderId(int orderId); // Useful for fetching all items of an order

    void updateOrderItem(OrderItems orderItem);

    void deleteOrderItem(int orderItemId);

	
}
