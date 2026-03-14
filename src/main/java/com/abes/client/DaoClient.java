package com.abes.client;

import com.abes.dao.OrderDao;
import com.abes.dao.OrderDaoImpl;
import com.abes.entity.Customer;
import com.abes.entity.Order;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class DaoClient {

	static OrderDao dao = new OrderDaoImpl();
	static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {
		String opt = null;
		do {
			System.out.println("1-ADD, 2-VIEW BY ORDER ID, 3-VIEW BY CUSTOMER NAME");
			int choice = scan.nextInt();
			processMenu(choice);
			System.out.println("Press y to continue");
			opt = scan.next();
		} while (opt.equalsIgnoreCase("y"));
	}

	public static void processMenu(int mtype) {
		switch (mtype) {
		case 1:
			addOrder();
			break;
		case 2:
			viewOrderByOrderID();
			break;
		case 3:
			viewOrdersByCustName();
			break;
		default:
			System.out.println("Invalid option");
		}
	}

	public static void addOrder() {
	    scan.nextLine();
	    System.out.println("Enter customer id: ");
	    int cid = Integer.parseInt(scan.nextLine());
	    System.out.println("Enter order amount: ");
	    double amt = Double.parseDouble(scan.nextLine());

	    Customer c = new Customer();
	    c.setCustomerId(cid);

	    Order o = new Order();
	    o.setOrderDate(LocalDate.now());
	    o.setOrderAmt(amt);
	    o.setCustomer(c);

	    dao.addOrder(o);
	}

	public static void viewOrderByOrderID() {
		System.out.println("Enter order id: ");
		int id = scan.nextInt();
		Order o = dao.viewOrderByID(id);
		if (o != null) {
			System.out.println(o);
		} else {
			System.out.println("No order found");
		}
	}

	public static void viewOrdersByCustName() {
	    scan.nextLine();
	    System.out.println("Enter customer name: ");
	    String name = scan.nextLine();
	    List<Order> list = dao.viewOrdersByCustomerName(name);
	    if (list.isEmpty()) {
	        System.out.println("No orders found");
	    } else {
	        for (Order o : list) {
	            System.out.println(o);
	        }
	    }
	}
}