package com.mycompany.discountappmvc.model;

import com.mycompany.discountappmvc.designpatterns.decorator.Component;
import com.mycompany.discountappmvc.designpatterns.decorator.ConcreteComponent;
import com.mycompany.discountappmvc.designpatterns.decorator.concreteDecorators.CategoryDecorator;
import com.mycompany.discountappmvc.designpatterns.decorator.concreteDecorators.CouponDecorator;
import com.mycompany.discountappmvc.designpatterns.decorator.concreteDecorators.PercentDecorator;
import com.mycompany.discountappmvc.model.product.Product;

public class DiscountManager {

	private static final DiscountManager instance = new DiscountManager();

	private DiscountManager() {
	}

	public static DiscountManager getInstance() {
		return instance;
	}

	public double calculateProductPrice(double price, int amount) {

		double totalPrice = price * amount;
		return totalPrice;
	}

	public double applyGeneralDiscount(Product product) {
		Component component = new ConcreteComponent();
		component = new PercentDecorator(component);
		component = new CouponDecorator(component);

		return component.apply(product);
	}

	public double applyCategoryDiscount(Product product) {
		Component component = new ConcreteComponent();
		component = new CategoryDecorator(component);
		component = new CouponDecorator(component);

		return component.apply(product);
	}

}
