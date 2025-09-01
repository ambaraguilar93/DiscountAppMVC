package com.mycompany.discountappmvc.controller;

import java.util.List;

import com.mycompany.discountappmvc.model.order.Order;
import com.mycompany.discountappmvc.model.order.OrderRepository;
import com.mycompany.discountappmvc.model.product.Product;
import com.mycompany.discountappmvc.model.product.ProductRepository;
import com.mycompany.discountappmvc.model.user.User;
import com.mycompany.discountappmvc.model.user.UserRepository;
import com.mycompany.discountappmvc.view.OrderView;

public class OrderController {

	private final OrderRepository orderRepository;
	private final OrderView orderView;

	private UserRepository userRepository;
	private ProductRepository productRepository;

	public OrderController(OrderView orderView, OrderRepository orderRepository, ProductRepository productRepository,
			UserRepository userRepository) {

		this.orderView = orderView;
		this.orderRepository = orderRepository;

		this.userRepository = userRepository;
		this.productRepository = productRepository;
	}

	public boolean iniciarMenuOrder() {
		boolean continuar = true;
		boolean volverPedido = false;

		while (continuar) {
			orderView.mostrarMenuPedido();

			int opcion = orderView.leerOpcion();

			switch (opcion) {
				case 1:
					solicitarAgregarPedidos();
					break;

				case 2:
					mostrarPedido();
					break;

				case 3:
					volverPedido = true;
					continuar = false;
					break;

				case 4:
					finalizarApp();
					continuar = false;
					continue;

				default:
					System.out.println("Entrada invalida, ingrese otra opcion.");
					break;
			}
		}
		return volverPedido;
	}

	private void solicitarAgregarPedidos() {
		List<Product> products = productRepository.getAllProducts();
		User user = userRepository.getActiveUser();
		Order order = orderView.solicitarPedido(products, user);
		orderRepository.saveOrder(order);
		productRepository.removeAllProducts();
	}

	private void mostrarPedido() {

		List<Order> orders = orderRepository.findAllOrders();

		orderView.mostrarPedido(orders);

	}

	private void finalizarApp() {
		orderView.salir();
	}

}
