package com.mycompany.discountappmvc.model.product;

import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

	private List<Product> products;

	public ProductRepository() {
		this.products = new ArrayList<>();
	}

	public boolean saveProduct(Product product) {
		if (products.contains(product)) {
			return false;
		}
		return products.add(product);
	}

	public Product findProductById(String id) {
		for (Product product : products) {
			if (product.getProductId().equals(id)) {
				return product;
			}
		}
		return null;
	}

	public boolean removeProduct(Product product) {
		if (product == null) {
			System.out.println("El producto no puede ser nulo.");
			return false;
		}

		products.remove(product);
		return true;

	}

	public boolean removeAllProducts() {
		products.removeAll(products);
		return true;
	}

	public List<Product> getAllProducts() {
		return new ArrayList<>(products);
	}

}
