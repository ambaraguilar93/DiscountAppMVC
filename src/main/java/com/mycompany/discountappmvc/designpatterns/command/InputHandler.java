package com.mycompany.discountappmvc.designpatterns.command;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

import com.mycompany.discountappmvc.model.product.Product;

public class InputHandler {

	private Map<String, Command> commands = new HashMap<>();
	private Stack<Command> history = new Stack<>();

	public void addCommand(String key, Command command) {
		commands.put(key, command);
	}

	public void handleInput(Product product) {
		Command command = commands.get(product.getProductId());

		if (command != null) {
			command.execute(product);
			history.add(command);
		} else {
			System.out.println("El comando no es reconocido.");
		}
	}

	public Set<String> getRegisteredCommands() {
		return new HashSet<>(commands.keySet());
	}

	public List<Command> getHistory() {
		return new ArrayList<>(history);
	}
}
