package com.mycompany.discountappmvc.view;

import java.util.Scanner;

import com.mycompany.discountappmvc.model.user.User;

public class UserView {

	private Scanner scanner;

	public UserView() {
		this.scanner = new Scanner(System.in);
	}

	public void mostrarMenuUsuario() {
		System.out.println("\n=== REGISTRO DE USUARIOS ===\n");
		System.out.println("1. Registrese");
		System.out.println("2. Salir");
		System.out.println("Ingrese opcion: ");
	}

	public int leerOpcion() {
		try {
			int opcion = scanner.nextInt();
			scanner.nextLine();
			return opcion;
		} catch (Exception e) {
			scanner.nextInt();
			return -1;
		}
	}

	public User solicitarDatosUser() {
		System.out.println("=== REGISTRAR USUARIO ===");

		String rut;
		do {
			System.out.println("Ingrese su RUT: ");
			rut = scanner.nextLine();

			if (rut.isEmpty()) {
				System.out.println("Este campo no puede estar vacío.");
				continue;
			}

			if (!rut.matches("\\d{1,2}\\.\\d{3}\\.\\d{3}-[0-9kK]")) {
				System.out.println("El RUT debe cumplir el formato solicitado (ej: 12.345.678-K).");
				continue;
			}
			break;

		} while (true);

		String nombre;
		do {
			System.out.println("Ingrese su nombre: ");
			nombre = scanner.nextLine();

			if (nombre.isEmpty()) {
				System.out.println("Este campo no puede estar vacio.");
			}
		} while (nombre.isEmpty());

		return new User(rut, nombre);
	}

}
