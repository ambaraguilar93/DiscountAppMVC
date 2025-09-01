package com.mycompany.discountappmvc.designpatterns.decorator;

import com.mycompany.discountappmvc.model.product.Product;

public class ConcreteComponent implements Component {

	@Override
	public double apply(Product product) {
		return product.getBasePrice();
	}

}
