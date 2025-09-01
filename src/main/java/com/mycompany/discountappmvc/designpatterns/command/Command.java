package com.mycompany.discountappmvc.designpatterns.command;

import com.mycompany.discountappmvc.model.product.Product;

public interface Command {

	boolean execute(Product product);

}
