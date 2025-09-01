package com.mycompany.discountappmvc.designpatterns.decorator.concreteDecorators;

import com.mycompany.discountappmvc.designpatterns.decorator.Component;
import com.mycompany.discountappmvc.designpatterns.decorator.Decorator;
import com.mycompany.discountappmvc.model.product.Product;

public class PercentDecorator extends Decorator {

	private static final double TENPERCENT_DISCOUNT = 0.9;

	public PercentDecorator(Component component) {
		super(component);
	}

	@Override
	public double apply(Product product) {
		double price = component.apply(product);
		double finalPrice = price * TENPERCENT_DISCOUNT;
		return finalPrice;
	}

}
