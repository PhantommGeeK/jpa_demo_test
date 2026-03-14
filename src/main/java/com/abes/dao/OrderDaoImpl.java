package com.abes.dao;

import com.abes.entity.Customer;
import com.abes.entity.Order;
import jakarta.persistence.*;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

	EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");

	public void addOrder(Order o) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		Customer c = em.find(Customer.class, o.getCustomer().getCustomerId());
		if (c == null) {
			System.out.println("Customer not found");
			tx.rollback();
			em.close();
			return;
		}
		o.setCustomer(c);
		em.persist(o);
		tx.commit();
		System.out.println("Order added, Order ID is: " + o.getOrderId());
		em.close();
	}

	public Order viewOrderByID(int id) {
		EntityManager em = emf.createEntityManager();
		Order o = em.find(Order.class, id);
		em.close();
		return o;
	}

	public List<Order> viewOrdersByCustomerName(String name) {
		EntityManager em = emf.createEntityManager();
		List<Order> list = em.createQuery("select o from Order o where o.customer.customerName = :cname", Order.class)
				.setParameter("cname", name)
				.getResultList();
		em.close();
		return list;
	}
}