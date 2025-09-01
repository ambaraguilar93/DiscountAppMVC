package com.mycompany.discountappmvc.designpatterns.decorator.concreteDecorators;

import com.mycompany.discountappmvc.designpatterns.decorator.Component;
import com.mycompany.discountappmvc.designpatterns.decorator.Decorator;
import com.mycompany.discountappmvc.model.product.Product;

public class CouponDecorator extends Decorator {

	private static final String COUPON_DISCOUNT = "PROMO15";
	private static final double COUPON_DISCOUNT_PERCENT = 0.15;

	public CouponDecorator(Component component) {
		super(component);
	}

	@Override
	public double apply(Product product) {
		double basePrice = component.apply(product);
		String coupon = product.getCoupon();
		double discountPrice = 0.0;

		if (coupon != null && coupon.equalsIgnoreCase(COUPON_DISCOUNT)) {
			discountPrice = basePrice * COUPON_DISCOUNT_PERCENT;
			double finalPrice = basePrice - discountPrice;
			return finalPrice;
		}

		return basePrice;
	}

}
