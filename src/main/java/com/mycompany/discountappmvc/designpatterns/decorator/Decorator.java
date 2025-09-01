package com.mycompany.discountappmvc.designpatterns.decorator;

public abstract class Decorator implements Component {

	protected Component component;

	protected Decorator(Component component) {
		this.component = component;
	}
}
