package com.mycompany.discountappmvc.designpatterns.decorator;

import com.mycompany.discountappmvc.model.product.Product;

public interface Component {

	double apply(Product product);

}
