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
		System.out.println("1. Confirmar Compra");
		System.out.println("2. Mostrar pedidos");
		System.out.println("3. Volver a Menu Pedido");
		System.out.println("4. Salir");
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
		if (orders.isEmpty()) {
			System.out.println("No hay pedidos confirmados.");
		}
		System.out.println("=== LISTA DE PEDIDOS FINALIZADOS ===");

		for (Order order : orders) {
			System.out.println(order.toString());
		}
	}

	public void salir() {
		System.out.println("Gracias por usar nuestro servicio.");
		System.out.println("Saliendo del sistema.");
	}

}
