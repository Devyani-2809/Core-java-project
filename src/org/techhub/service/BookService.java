package org.techhub.service;

import org.techhub.model.*;
public interface BookService {
	
	public boolean isAddNewBook(BookModel model);
	
     public void showBooks();
     public boolean updateBook(String oldName, BookModel model);
     public boolean deleteBook(String name);
     public BookModel searchBook(String name);
     public void showAvailableBooks();
     public BookModel SearchBook(String name);
}
