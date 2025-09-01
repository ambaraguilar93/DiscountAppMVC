package com.mycompany.discountappmvc.model.user;

import java.util.Stack;

public class UserRepository {

	Stack<User> users;

	public UserRepository() {
		this.users = new Stack<>();
	}

	public boolean saveUser(User user) {
		if (users.contains(user)) {
			return false;
		}

		return users.add(user);
	}

	public User getActiveUser() {
		return users.peek();
	}

}
