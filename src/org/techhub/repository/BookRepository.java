package org.techhub.repository;

import org.techhub.model.BookModel;

public interface BookRepository {
	public boolean isAddNewBook(BookModel model);

	public BookModel[] getAllBooks();

	public boolean updateBook(String oldName, BookModel model);

	public boolean deleteBook(String name);

	public BookModel searchBook(String name);

	public BookModel SearchBook(String name);
}
