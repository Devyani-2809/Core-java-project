package org.techhub.dashboard;
import java.util.*;
import org.techhub.model.BookModel;
import org.techhub.service.BookService;
import org.techhub.service.BookServiceImp1;
import org.techhub.service.MemberService;
import org.techhub.service.MemberServiceImp1;

public class UserDashBoard {
	BookService bookService=new BookServiceImp1();
	MemberService memService = new MemberServiceImp1();
	int choice;
	public UserDashBoard() {
	
		Scanner xyz = new Scanner(System.in);

        do {

            System.out.println("========== USER DASHBOARD ==========");
            System.out.println("1. View Available Books");
            System.out.println("2. Search Book");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Reserve Book");
            System.out.println("6. View Book History");
            System.out.println("7. Logout");
            System.out.println("Enter Your Choice");

            choice = xyz.nextInt();

            switch (choice) {

            case 1:

                bookService.showAvailableBooks();

                break;

            case 2:

            	xyz.nextLine();

            	System.out.println("Enter Book Name To Search:");

            	String name = xyz.nextLine();

            	BookModel book = bookService.SearchBook(name);

            	if(book != null)
            	{
            	    System.out.println("Book Found");
            	    System.out.println("Name : "+book.getName());
            	    System.out.println("Author : "+book.getAuthor());
            	    System.out.println("Price : "+book.getPrice());
            	}
            	else
            	{
            	    System.out.println("Book Not Found");
            	}

                break;

            case 3:
            	System.out.println("Enter Book ID:");
                int bookId = xyz.nextInt();

                System.out.println("Enter Member ID:");
                int memId = xyz.nextInt();


                boolean result = memService.isAllocateBook(bookId, memId);


                if(result)
                {
                    System.out.println("Book Borrowed Successfully...");
                }
                else
                {
                    System.out.println("Book Cannot be Borrowed...");
                }
                break;

            case 4:
            	System.out.println("Enter Book ID:");
            	int bookId1 = xyz.nextInt();


            	System.out.println("Enter Member ID:");
            	int memId1 = xyz.nextInt();


            	boolean result2 = memService.returnBook(bookId1, memId1);


            	if(result2)
            	{
            	    System.out.println("Book Returned Successfully...");
            	}
            	else
            	{
            	    System.out.println("Book Return Failed...");
            	}

                break;

            case 5:
            	System.out.println("Enter Book ID:");

            	int bookId2 = xyz.nextInt();


            	System.out.println("Enter Member ID:");

            	int memId2 = xyz.nextInt();


            	boolean result3 = memService.reserveBook(bookId2, memId2);


            	if(result3)
            	{
            	    System.out.println("Book Reserved Successfully...");
            	}
            	else
            	{
            	    System.out.println("Book Cannot be Reserved...");
            	}
               
                break;

            case 6:

            	System.out.println("Enter Member ID:");

            	int memId3=xyz.nextInt();

            	memService.showBookHistory(memId3);
                break;

            case 7:

                System.out.println("Logout Successfully");

                break;

            default:

                System.out.println("Wrong Choice");

            }

        } while (choice != 7);

    }	
	}
