package com.mycompany.discountappmvc.designpatterns.decorator.concreteDecorators;

import com.mycompany.discountappmvc.designpatterns.decorator.Component;
import com.mycompany.discountappmvc.designpatterns.decorator.Decorator;
import com.mycompany.discountappmvc.model.product.Product;

public class CategoryDecorator extends Decorator {

	private static final double TWENTYPERCENT_DISCOUNT = 0.8;
	private static final String CATEGORY_DISCOUNT = "polera";

	public CategoryDecorator(Component component) {
		super(component);

	}

	@Override
	public double apply(Product product) {
		double price = component.apply(product);

		if (product.getProductName().equalsIgnoreCase(CATEGORY_DISCOUNT)) {
			double finalPrice = price * TWENTYPERCENT_DISCOUNT;
			return finalPrice;
		}
		return price;
	}

}
