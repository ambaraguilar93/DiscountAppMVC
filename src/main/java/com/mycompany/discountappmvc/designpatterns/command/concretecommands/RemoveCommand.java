package com.mycompany.discountappmvc.designpatterns.command.concretecommands;

import com.mycompany.discountappmvc.designpatterns.command.Command;
import com.mycompany.discountappmvc.model.product.Product;
import com.mycompany.discountappmvc.model.product.ProductRepository;

public class RemoveCommand implements Command {

	private ProductRepository productRepository;
	private Product product;

	public RemoveCommand(ProductRepository productRepository, Product product) {
		this.productRepository = productRepository;
		this.product = product;

	}

	@Override
	public boolean execute(Product product) {
		return productRepository.removeProduct(product);
	}

	@Override
	public String toString() {
		return "RemoveCommand [product=" + product + "]";
	}
}
