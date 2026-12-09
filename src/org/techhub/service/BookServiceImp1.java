package org.techhub.service;

import org.techhub.model.BookModel;
import org.techhub.repository.BookRepository;
import org.techhub.repository.BookRepositoryImp1;

public class BookServiceImp1 implements BookService {
   
	BookRepository bookRepo=new BookRepositoryImp1();
	@Override
	public boolean isAddNewBook(BookModel model) {
		
		if(model.getName().length()==0 && model. getAuthor().length()==0) {
			return false;//avoid calling database API
		}
		else {
		   return bookRepo.isAddNewBook(model);
	 }
  }
	@Override
	public void showBooks() {
		BookModel arr[]=bookRepo.getAllBooks();
		int count=0;
		for(int i=0;i<arr.length;i++) {
			BookModel model=arr[i];
			if(model!=null) {
				System.out.println(model.getId()+"\t"+model.getName()+"\t"+model.getAuthor()+model.getPrice());
				++count;
			}
		}
		
		System.out.println("space for adding new book "+(arr.length-count));
	}
	@Override
	public boolean updateBook(String oldName, BookModel model) {
		 return bookRepo.updateBook(oldName, model);
	}
	@Override
	public boolean deleteBook(String name) {
	
		return bookRepo.deleteBook(name);
	}
	@Override
	public BookModel searchBook(String name) {
		
		return bookRepo.searchBook(name);
	}
	
	@Override
	public void showAvailableBooks() {
		 BookModel books[] = bookRepo.getAllBooks();

		    System.out.println("ID\tNAME\tAUTHOR\tPRICE");

		    for (int i = 0; i < books.length; i++) {

		        if (books[i] != null && !books[i].isStatus()) {

		            System.out.println(
		                    books[i].getId() + "\t"
		                  + books[i].getName() + "\t"
		                  + books[i].getAuthor() + "\t"
		                  + books[i].getPrice());

		        }
		    }
		
	}
	@Override
	public BookModel SearchBook(String name) {
		// TODO Auto-generated method stub
		return bookRepo.SearchBook(name);
	}

}