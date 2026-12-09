package org.techhub.model;

import org.techhub.repository.BookRepositoryImp1;

public class MemberModel extends UserModel {

	private BookModel book[]=new BookModel[BookRepositoryImp1.getTotalBookCount()];
	private BookModel reservedBooks[] = 
	        new BookModel[BookRepositoryImp1.getTotalBookCount()];
	private BookModel history[] =
	        new BookModel[BookRepositoryImp1.getTotalBookCount()];

	private int historyIndex = 0;
	int reserveIndex = 0;
	int index=0;
	private int deposit;// 1000

	public int getDeposit() {
		return deposit;
	}

	public void setDeposit(int deposit) {
		this.deposit = deposit;
	}

	public int getBookcount() {
		return bookcount;
	}

	public void setBookcount(int bookcount) {
		this.bookcount = bookcount;
	}

	public int getBookCharges() {
		return bookCharges;
	}

	public void setBookCharges(int bookCharges) {
		this.bookCharges = bookCharges;
	}

	public BookModel[] getBooks() {
		return book;
	}

	public void setBook(BookModel book) {
		this.book[index] = book;
		index++;
	}
	public BookModel[] getReservedBooks()
	{
	    return reservedBooks;
	}
	public BookModel[] getHistory()
	{
	    return history;
	}
	public boolean removeBook(int bookId)
	{
	    for(int i=0;i<book.length;i++)
	    {
	        if(book[i]!=null && book[i].getId()==bookId)
	        {
	            book[i]=null;
	            return true;
	        }
	    }

	    return false;
	}
	private int bookcount;// 2
	private int bookCharges;// 100


	public MemberModel() {

	}

	public MemberModel(int id, String name, String email, String contact) {
		super(id, name, email, contact);

	}

	public MemberModel(String email, String contact) {
		super(email, contact);
		int libSize = BookRepositoryImp1.getTotalBookCount();
	}
	public void reserveBook(BookModel book)
	{
	    reservedBooks[reserveIndex] = book;
	    reserveIndex++;
	}
	public void addBookHistory(BookModel book)
	{
	    history[historyIndex] = book;
	    historyIndex++;
	}
}
