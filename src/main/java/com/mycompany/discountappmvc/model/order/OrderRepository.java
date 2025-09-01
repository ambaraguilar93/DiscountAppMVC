package com.mycompany.discountappmvc.model.order;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {

	List<Order> orders;

	public OrderRepository() {
		this.orders = new ArrayList<>();
	}

	public boolean saveOrder(Order order) {
		if (orders.contains(order)) {
			return false;
		}
		return orders.add(order);
	}

	public void removeOrder(Order order) {
		if (order == null) {
			System.out.println("La orden no puede ser nula.");
			return;
		}

		if (!orders.contains(order)) {
			System.out.println("La orden no existe.");
			return;
		}
		orders.remove(order);

	}

	public List<Order> findAllOrders() {
		if (orders.isEmpty()) {
			System.out.println("La lista esta vacia.");
		}
		return orders;
	}

}
