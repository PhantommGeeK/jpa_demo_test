package com.abes.dao;

import com.abes.entity.Order;
import java.util.List;

public interface OrderDao {
	void addOrder(Order o);
	Order viewOrderByID(int id);
	List<Order> viewOrdersByCustomerName(String name);
}