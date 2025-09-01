package com.mycompany.discountappmvc.controller;

import java.util.List;

import com.mycompany.discountappmvc.designpatterns.command.Command;
import com.mycompany.discountappmvc.designpatterns.command.InputHandler;
import com.mycompany.discountappmvc.designpatterns.command.concretecommands.AddCommand;
import com.mycompany.discountappmvc.designpatterns.command.concretecommands.RemoveCommand;
import com.mycompany.discountappmvc.model.product.Product;
import com.mycompany.discountappmvc.model.product.ProductRepository;
import com.mycompany.discountappmvc.view.ProductView;

public class ProductController {

	private ProductRepository productRepository;
	private final ProductView productView;
	// private AddCommand addCommand;
	// private RemoveCommand removeCommand;
	private InputHandler inputHandler;

	public ProductController(ProductRepository productRepository, ProductView productView) {
		this.productRepository = productRepository;
		this.productView = productView;
		// this.addCommand = new AddCommand(productRepository, product);
		// this.removeCommand = new RemoveCommand(productRepository, product);
		this.inputHandler = new InputHandler();
	}

	public boolean iniciarMenuProducto() {
		boolean continuar = true;
		boolean volver = false;

		while (continuar) {
			productView.mostrarMenuProducto();

			int opcion = productView.leerOpcion();

			switch (opcion) {
				case 1:
					addProduct();
					break;

				case 2:
					removeProduct();
					break;

				case 3:
					showAllProducts();
					break;

				case 4:
					showCommands();
					break;

				case 5:
					continuar = false;
					break;

				case 6:
					volver = true;
					continuar = false;
					break;

				default:
					System.out.println("Opcion invalida, ingrese una otra opcion.");
					break;
			}
		}
		return volver;
	}

	public boolean validateData(Product product) {

		if (product.getProductName() == null || product.getProductName().isEmpty()) {
			return false;
		}
		if (product.getBasePrice() <= 0) {
			return false;
		}
		return true;
	}

	public void addProduct() {
		Product product = productView.solicitarDatosProducto();
		if (validateData(product)) {
			// boolean agregado = productRepository.saveProduct(product);
			// boolean agregado = addCommand.execute(product);

			Command nuevoCommand = new AddCommand(productRepository, product);
			boolean agregado = nuevoCommand.execute(product);
			inputHandler.addCommand(product.getProductId(), nuevoCommand);
			inputHandler.handleInput(product);

			if (agregado) {
				System.out.println("Producto agregado correctamente.");
			} else {
				System.out.println("Producto no fue agregado.");
			}
		}
	}

	public void removeProduct() {
		List<Product> products = productRepository.getAllProducts();
		Product product = productView.solicitarEliminacionProducto(products);
		// productRepository.removeProduct(product);
		// removeCommand.execute(product);
		Command nuevoCommand = new RemoveCommand(productRepository, product);
		nuevoCommand.execute(product);

		inputHandler.addCommand(product.getProductId(), nuevoCommand);
		inputHandler.handleInput(product);

	}

	public void showAllProducts() {

		List<Product> products = productRepository.getAllProducts();

		productView.mostrarListaProductos(products);
	}

	public void showCommands() {

		List<Command> history = inputHandler.getHistory();
		// List<Product> products = productRepository.getAllProducts();

		productView.mostrarCommand(history);

	}

}
