package org.techhub.client;
import java.util.*;

import org.techhub.service.ValidateUserService;
import org.techhub.model.*;

public class libraryManagmentApplication {

	public static void main(String[] args) {
		
 ValidateUserService userService=new ValidateUserService();
 UserModel user=null;
 UserModel members[];
		
 do {
	 Scanner xyz=new Scanner(System.in);
	 System.out.println("1:Admin Login");
	 System.out.println("2:User your choice");
	 System.out.println("3:Enter your choice");
	 int choice=xyz.nextInt();
	 xyz.nextLine();
	 System.out.println("enter username and password");
	 String email=xyz.nextLine();
	 String contact=xyz.nextLine();
	 switch(choice) {
	 case 1:
		 user=new AdminModel(email,contact);
		 userService.validateUser(user);
		 break;
	 case 2:
		 user=new MemberModel(email,contact);
		 userService.validateUser(user);
		 break;
	 case 3:System.exit(0);
		 break;
	default:
		System.out.println("wrong choice");
	 }
 }while(true);
	 
	}
}
