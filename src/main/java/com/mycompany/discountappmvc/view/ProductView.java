package com.mycompany.discountappmvc.view;

import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.mycompany.discountappmvc.designpatterns.command.Command;
import com.mycompany.discountappmvc.model.DiscountManager;
import com.mycompany.discountappmvc.model.product.Product;

public class ProductView {

	private Scanner scanner;

	DecimalFormat df = new DecimalFormat("#,###.00");

	public ProductView() {
		this.scanner = new Scanner(System.in);

	}

	public void mostrarMenuProducto() {
		System.out.println("=== MENU PRODUCTO ===");
		System.out.println("1. Agregar producto");
		System.out.println("2. Eliminar producto");
		System.out.println("3. Ver productos");
		System.out.println("4. Ver Commands");
		System.out.println("5. Finalizar Compra");
		System.out.println("6. Volver a Menu Usuario");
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

	public Product solicitarDatosProducto() {
		System.out.println("=== AGREGAR PRODUCTO ===");

		String nombreProducto = "";
		int productoSeleccionado = 0;
		do {

			System.out.println("\n=== PRODUCTOS DISPONIBLES ===");
			System.out.println("1. Poleras");
			System.out.println("2. Pantalones");
			System.out.println("3. Zapatos");
			System.out.println("4. Chalecos");
			// System.out.println("5. Terminar compra");

			System.out.println("\nSeleccione un producto de la lista: ");

			try {
				productoSeleccionado = Integer.parseInt(scanner.nextLine());
			} catch (NumberFormatException e) {
				productoSeleccionado = 0;
			}

			switch (productoSeleccionado) {

				case 1:
					nombreProducto = "Polera";
					break;
				case 2:
					nombreProducto = "Pantalon";
					break;
				case 3:
					nombreProducto = "Zapatos";
					break;
				case 4:
					nombreProducto = "Chaleco";
					break;
				default:
					System.out.println("Opcion invalida, intente nuevamente.");
					break;
			}

			double precioBase;

			while (true) {
				System.out.println("Ingrese el precio de " + nombreProducto);

				try {
					precioBase = scanner.nextDouble();
					scanner.nextLine();

					if (precioBase <= 0) {
						System.out.println("El precio no puede ser 0 o menor.");
						continue;
					}
					break;

				} catch (InputMismatchException e) {
					System.out.println("Entrada invalida. Ingrese un numero.");
					scanner.nextLine();
				}
			}

			int cantidadProducto;
			while (true) {
				System.out.println("Ingrese cantidad que desea: ");

				try {

					cantidadProducto = scanner.nextInt();
					scanner.nextLine();

					if (cantidadProducto <= 0) {
						System.out.println("La cantidad de productos no puede ser 0 o menor.");
						continue;
					}
					break;

				} catch (InputMismatchException e) {
					System.out.println("Entrada invalida. Ingrese un numero.");
					scanner.nextLine();
				}

			}

			String cupon;
			while (true) {
				System.out.println("Ingrese cupon de descuento: ");
				System.out.println("PROMO15 o deje vacio.");
				cupon = scanner.nextLine();

				if (cupon.equalsIgnoreCase("PROMO15") || cupon.isEmpty()) {
					break;
				} else {
					System.out.println("El cupón no es válido.");
				}
			}

			DiscountManager discount = DiscountManager.getInstance();

			double totalPrice = discount.calculateProductPrice(precioBase, cantidadProducto);
			Product productoObj = new Product(nombreProducto, totalPrice, cantidadProducto, cupon);

			double finalPrice;
			if (nombreProducto.equalsIgnoreCase("polera")) {
				finalPrice = discount.applyCategoryDiscount(productoObj);
			} else {
				finalPrice = discount.applyGeneralDiscount(productoObj);
			}

			// Command add = new AddCommand(cart, productoObj);

			// invoker.addCommand(productoObj.getProductId(), add);
			// invoker.handleInput(productoObj.getProductId());

			System.out.println("\n=== RESUMEN DE COMPRA ===");
			System.out.println("Producto seleccionado: " + nombreProducto);
			System.out.println("Precio base: " + df.format(precioBase));
			System.out.println("Cantidad de " + nombreProducto + ": " + cantidadProducto);
			System.out.println("Precio total: " + df.format(totalPrice));
			System.out.println("Total a pagar con descuentos: " + df.format(finalPrice));

			return productoObj;

		} while (productoSeleccionado != 5);
	}

	public Product solicitarEliminacionProducto(List<Product> products) {
		System.out.println("=== LISTA DE PRODUCTOS ===");

		if (products == null || products.isEmpty()) {
			System.out.println("Lista de productos vacía.");
			return null;
		}

		for (int i = 0; i < products.size(); i++) {
			System.out.println((i + 1) + ". " + products.get(i));
		}

		int index;
		while (true) {
			System.out.println("Ingrese el índice del producto que desea eliminar: ");

			try {
				index = scanner.nextInt();
				scanner.nextLine();

				if (index <= 0 || index > products.size()) {
					System.out.println("El índice no es válido.");
					continue;
				}
				break;
			} catch (InputMismatchException e) {
				System.out.println("Entrada inválida. Ingrese un número.");
				scanner.nextLine();
			}
		}

		// Aquí remueves el producto en la posición index-1 y lo retornas
		Product removed = products.remove(index - 1);
		System.out.println("Producto eliminado: " + removed);
		return removed;
	}

	public void mostrarListaProductos(List<Product> products) {

		System.out.println("=== LISTA DE PRODUCTOS ===");
		if (products == null || products.isEmpty()) {
			System.out.println("Lista de productos vacia.");
			return;
		}

		for (int i = 0; i < products.size(); i++) {
			System.out.println((i + 1) + ". " + products.get(i));
		}

	}

	public void mostrarCommand(List<Command> history) {
		System.out.println("=== LISTA COMMANDS ===");
		if (history == null || history.isEmpty()) {
			System.out.println("Lista commands esta vacia.");
		}

		for (int i = 0; i < history.size(); i++) {

			System.out.println((i + 1) + ". " + history.get(i).toString());

		}
	}

}
