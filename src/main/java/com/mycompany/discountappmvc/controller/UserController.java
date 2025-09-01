package com.mycompany.discountappmvc.controller;

import com.mycompany.discountappmvc.model.user.User;
import com.mycompany.discountappmvc.model.user.UserRepository;
import com.mycompany.discountappmvc.view.UserView;

public class UserController {

	private final UserRepository userRepository;
	private final UserView userView;

	public UserController(UserRepository userRepository, UserView userView) {
		this.userRepository = userRepository;
		this.userView = userView;
	}

	public boolean iniciarMenuUser() {
		boolean continuar = true;
		boolean salir = false;

		while (continuar) {
			userView.mostrarMenuUsuario();

			int opcion = userView.leerOpcion();

			switch (opcion) {
				case 1:
					addUser();
					continuar = false;
					break;

				case 2:
					salir = true;
					continuar = false;
					System.out.println("Saliendo de app..");
					break;

				default:
					System.out.println("Opcion seleccionada no es valida.");
					break;
			}
		}
		return salir;
	}

	public boolean validateData(User user) {

		if (user.getRut() == null || user.getRut().trim().isEmpty()) {
			return false;
		}

		if (user.getRut().length() != 11 && user.getRut().length() != 12) {
			return false;
		}

		if (!user.getRut().matches("\\d{1,2}\\.\\d{3}\\.\\d{3}[-][0-9kK]{1}")) {
			return false;
		}

		if (user.getName() == null || user.getName().isEmpty()) {
			return false;
		}
		return true;
	}

	public void addUser() {
		User user = userView.solicitarDatosUser();
		if (validateData(user)) {
			boolean agregado = userRepository.saveUser(user);

			if (agregado) {
				System.out.println("Usuario registrado correctamente.");
			} else {
				System.out.println("Ya existe este usuario.");
			}
		}
	}

}
