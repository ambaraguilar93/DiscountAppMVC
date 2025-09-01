package com.mycompany.discountappmvc.model.order;

import java.util.List;
import java.util.UUID;

import com.mycompany.discountappmvc.model.product.Product;
import com.mycompany.discountappmvc.model.user.User;

public class Order {

	private String id;
	private List<Product> products;
	private User user;

	public Order(List<Product> products, User user) {
		this.id = UUID.randomUUID().toString();
		this.products = products;
		this.user = user;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", products=" + products + ", user=" + user + "]";
	}

}
