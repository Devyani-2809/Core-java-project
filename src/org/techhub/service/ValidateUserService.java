package org.techhub.service;

import org.techhub.dashboard.AdminDashBoard;
import org.techhub.dashboard.UserDashBoard;
import org.techhub.model.UserModel;

public class ValidateUserService {

	UserModel user;
	public void validateUser(UserModel user) {
		this.user=user;
		if(user.getEmail().equals("admin@gmail.com") && user.getContact().equals("12345")) {
			System.out.println("Admin login success......");
			AdminDashBoard dashBoard=new AdminDashBoard();
		}
		else if(user.getEmail().equals("user@gmail.com") && user.getContact().equals("4567")) {
			System.out.println("User login success.......");
			UserDashBoard userDashBoard=new UserDashBoard();
		}
		else {
			System.out.println("Invalid username and password");
		}
	}
}
