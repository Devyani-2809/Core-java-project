package org.techhub.dashboard;

import java.util.*;
import org.techhub.model.*;
import org.techhub.service.*;
public class AdminDashBoard {
  int choice;
	public AdminDashBoard() {
		Scanner xyz=new Scanner(System.in);
		BookService bookService=new BookServiceImp1();
		MemberService memService=new MemberServiceImp1();
		do {
			System.out.println("1.ADD NEW BOOK");
			System.out.println("2.VIEW BOOK");
			System.out.println("3.UPDATE BOOK");
			System.out.println("4.DELETE BOOK");
			System.out.println("5.SEARCH BOOK");
			System.out.println("6.ADD NEW MEMBER");
			System.out.println("7.Remove member");
			System.out.println("8.VIEW ALL MEMBER");
			System.out.println("9.Generate report");
			System.out.println("10.ISSUE BOOK TO MEMBER");
			System.out.println("11.Veiw Allocated books by Memmberwise");
			System.out.println("12.View Returned Books");
			System.out.println("13.logout");
			System.out.println("14.Enter your choice");
			 choice=xyz.nextInt();
			switch(choice) {
			case 1:
				xyz.nextLine();
				System.out.println("enter the book name,author and price of book");
				String name=xyz.nextLine();
				String author=xyz.nextLine();
				int price=xyz.nextInt();
				BookModel model=new BookModel(name,author,price);
				boolean result=bookService.isAddNewBook(model);
				if(result)
				{
					System.out.println("New Book Added......");	
				}
				else
				{
					System.out.println("Book cannot Added");	
				}
				break;
			case 2:
				bookService.showBooks();
				break;
			case 3:
				 xyz.nextLine();

				    System.out.println("Enter Old Book Name:");
				    String oldName = xyz.nextLine();

				    System.out.println("Enter New Book Name:");
				    String newName = xyz.nextLine();

				    System.out.println("Enter New Author:");
				    String newAuthor = xyz.nextLine();

				    System.out.println("Enter New Price:");
				    int newPrice = xyz.nextInt();

				    BookModel updateModel = new BookModel(newName, newAuthor, newPrice);

				    boolean updateResult = bookService.updateBook(oldName, updateModel);

				    if (updateResult) {
				        System.out.println("Book Updated Successfully...");
				    } else {
				        System.out.println("Book Not Found...");
				    }
			    break;
			case 4:
				xyz.nextLine();

			    System.out.println("Enter Book Name To Delete");

			    String bookName = xyz.nextLine();

			    boolean deleteResult = bookService.deleteBook(bookName);

			    if(deleteResult)
			    {
			        System.out.println("Book Deleted Successfully");
			    }
			    else
			    {
			        System.out.println("Book Not Found");
			    }
				break;
			case 5:
				 xyz.nextLine();

				    System.out.println("Enter Book Name To Search:");

				    String bookName1 = xyz.nextLine();


				    BookModel book = bookService.searchBook(bookName1);


				    if(book != null)
				    {
				        System.out.println("Book Found");

				        System.out.println("----------------");

				        System.out.println("Book Name : "
				                + book.getName());

				        System.out.println("Author : "
				                + book.getAuthor());

				        System.out.println("Price : "
				                + book.getPrice());

				        System.out.println("----------------");
				    }
				    else
				    {
				        System.out.println("Book Not Found");
				    }
				break;
			case 6:
				xyz.nextLine();
				System.out.println("enter the name,email contact and deposite amount");
				name=xyz.nextLine();
				String email=xyz.nextLine();
				String contact=xyz.nextLine();
				int damount=xyz.nextInt();
				MemberModel memmodel=new MemberModel();
				memmodel.setName(name);
				memmodel.setEmail(email);
				memmodel.setContact(contact);
				memmodel.setDeposit(damount);
				result=memService.isAddNewMember(memmodel);
				if(result)
				{
					System.out.println("Member Added successfully.....");
				}else {
					System.out.println("Member is not Added...........");
				}
				
				break;
			case 7:
				 System.out.println("Enter Member ID To Remove:");

				    int id = xyz.nextInt();

				    boolean result1 = memService.removeMember(id);

				    if(result1)
				    {
				        System.out.println("Member Removed Successfully...");
				    }
				    else
				    {
				        System.out.println("Member Not Found...");
				    }
				    
				break;
			case 8:
				memService.showMembers();
			break;
			case 9:
				break;
			case 10:
				System.out.println("enter the Bookid and memberid");
				int bookId=xyz.nextInt();
				int memId=xyz.nextInt();
				result=memService.isAllocateBook(bookId,memId);
				if(result)
				{
					System.out.println("Book is allocated");
				}else {
					System.out.println("Book is not allocated beacause member id or book id is not exist");
				}
				break;
			case 11:
				memService.showMemberWiseBookDetail();
				break;
				default:
					System.out.println("Wrong choice");
			case 13:
				System.out.println("AdminDashboard Logout Successfully");
				break;
			}
		}while(choice!=13);
	}
	
}