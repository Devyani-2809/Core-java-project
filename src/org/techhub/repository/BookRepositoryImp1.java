package org.techhub.repository;

import org.techhub.model.BookModel;

public class BookRepositoryImp1 implements BookRepository{

	private static BookModel model[];//array of reference
	private static int index=0;
	
	private static int bookSize=5;
	public BookRepositoryImp1() {
		 index=0;
		 if (model == null) {
		        model = new BookModel[bookSize];
		        System.out.println("library Capacity " + bookSize);
		    }
	}
	@Override
	public boolean isAddNewBook(BookModel model) {
		// TODO Auto-generated method stub
		
		if(index<5)
		{
			model.setId(index+1);
			this.model[index]=model;
			index++;
			return true;
		}
		else {
		return false;
		}
	}
	@Override
	public BookModel[] getAllBooks() {
		// TODO Auto-generated method stub
		return model;
	}

	public static int getTotalBookCount() {
		// TODO Auto-generated method stub
		return bookSize;
	}
	@Override
	public boolean updateBook(String oldName, BookModel model) {
		for (int i = 0; i < this.model.length; i++) {

	        if (this.model[i] != null &&
	            this.model[i].getName().equalsIgnoreCase(oldName)) {

	            this.model[i].setName(model.getName());
	            this.model[i].setAuthor(model.getAuthor());
	            this.model[i].setPrice(model.getPrice());

	            return true;
	        }
	    }
		
		return false;
	}
	@Override
	public boolean deleteBook(String name) {
		 for(int i=0;i<model.length;i++)
		    {
		        if(model[i]!=null &&
		           model[i].getName().equalsIgnoreCase(name))
		        {
		            model[i]=null;
		            return true;
		        }
		    }
		return false;
	}
	@Override
	public BookModel searchBook(String name) {
		  for(int i=0; i<model.length; i++)
		    {
		        if(model[i] != null &&
		           model[i].getName().equalsIgnoreCase(name))
		        {
		            return model[i];
		        }
		    }
		return null;
	}
	@Override
	public BookModel SearchBook(String name) {
		 for(int i=0; i<model.length; i++)
		    {
		        if(model[i] != null &&
		           model[i].getName().equalsIgnoreCase(name))
		        {
		            return model[i];
		        }
		    }

		return null;
	}
}
