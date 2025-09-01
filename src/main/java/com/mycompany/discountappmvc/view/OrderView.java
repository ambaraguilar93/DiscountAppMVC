package com.mycompany.discountappmvc.view;

import java.util.List;
import java.util.Scanner;

import com.mycompany.discountappmvc.model.order.Order;
import com.mycompany.discountappmvc.model.product.Product;
import com.mycompany.discountappmvc.model.user.User;

public class OrderView {
	private Scanner scanner;

	public OrderView() {
		this.scanner = new Scanner(System.in);

	}

	public void mostrarMenuPedido() {
		System.out.println("=== MENU PEDIDO ===");
		System.out.println("1. Ver mis pedidos");
		System.out.println("2. Salir");
		System.out.println("Seleccione una opcion: ");
	}

	public int leerOpcion() {
		try {
			int opcion = scanner.nextInt();
			scanner.nextLine();
			return opcion;
		} catch (Exception e) {
			scanner.nextLine();
			return -1;
		}

	}

	public Order solicitarPedido(List<Product> products, User user) {

		for (Product product : products) {
			System.out.println(product.toString());
		}

		System.out.println("Usuario: " + user.getRut() + " " + user.getName());
		System.out.println("Orden realizada.");

		return new Order(products, user);

	}

	public void mostrarPedido(List<Order> orders) {
		System.out.println("=== LISTA DE PEDIDOS FINALIZADOS ===");

		for (Order order : orders) {
			System.out.println(order.toString());
		}
	}

}
