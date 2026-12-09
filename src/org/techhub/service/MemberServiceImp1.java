package org.techhub.service;

import org.techhub.model.BookModel;
import org.techhub.model.MemberModel;
import org.techhub.repository.BookRepository;
import org.techhub.repository.BookRepositoryImp1;
import org.techhub.repository.MemberRepository;
import org.techhub.repository.MemberRepositoryImp1;

public class MemberServiceImp1 implements MemberService{

	MemberRepository memRepo=new MemberRepositoryImp1();
	BookRepository bookRepo=new BookRepositoryImp1();
	int index=0;
	@Override
	public boolean isAddNewMember(MemberModel model) {
		if(model.getDeposit()<1000)
		{
			System.out.println("please deposite must be greater than 1000");
			return false;
		}else
		{
			return memRepo.isAddNewMember(model);
		
		}
	}
	@Override
	public void showMembers() {
		MemberModel models[]=memRepo.getAllMembers();	
		System.out.println("NAME\tEMAIL\tCONTACT\tDEPOSIT\tBOOKCOUNT\tBOOKCHARGES\tREMAIN DEPOSIT");
		for(MemberModel m:models)
		{
			if(m!=null) {
			System.out.println(m.getName()+"\t"+m.getEmail()+"\t"+m.getContact()+"\t"+m.getDeposit()+"\t\t"+m.getBookcount()+"\t\t"+m.getBookCharges()+"\t\t"+(m.getDeposit()-m.getBookCharges()));
			}
		}
	}
	public void showMemberWiseBookDetail() {
		MemberModel models[]=memRepo.getAllMembers();
		for(int i=0;i<models.length;i++)
		{
			if(models[i]!=null)
			{
				System.out.println("Member Name "+models[i].getName());
				BookModel bm[]=models[i].getBooks();
				System.out.println("=================================");
				System.out.println("Book Details");
				for(int j=0;j<bm.length;j++)
				{
					if(bm[j]!=null)
					{
					System.out.println(bm[j].getName()+"\t"+bm[j].getAuthor()+"\t"+bm[j].getPrice());
				}
				}
			}
		}
	}
	private MemberModel getMember(int memId)
	{
		MemberModel models[]=memRepo.getAllMembers();	
		for(int i=0;i<models.length;i++)
		{
			if(models[i]!=null && models[i].getId()==memId)
			{
				return models[i];
			}
		}
		return null;
	}
	private BookModel getBook(int bookId) {
		BookModel b[]=bookRepo.getAllBooks();
		for(int i=0;i<b.length;i++)
		{
			if(b[i]!=null && b[i].getId()==bookId) {
				return b[i];
			}
		}
		return null;
	}
	@Override
	public boolean isAllocateBook(int bookId, int memId) {
		MemberModel m=this.getMember(memId);
		BookModel b=this.getBook(bookId);
		System.out.println("M is"+m);
		System.out.println("B is "+b);
		if(m!=null && b!=null) {
			if(!b.isStatus()){
			b.setStatus(true);
			m.setBook(b);
			m.addBookHistory(b);
			return true;
			}
		}
		return false;
	}
	@Override
	public boolean removeMember(int id) {
		
		return  memRepo.removeMember(id);
	}
	@Override
	public boolean returnBook(int bookId, int memId) {
		 MemberModel m=this.getMember(memId);

		    BookModel b=this.getBook(bookId);


		    if(m!=null && b!=null)
		    {

		        if(b.isStatus())
		        {

		            b.setStatus(false);

		            m.removeBook(bookId);

		            return true;

		        }

		    }
		return false;
	}
	@Override
	public boolean reserveBook(int bookId, int memId) {
		 MemberModel m=this.getMember(memId);

		    BookModel b=this.getBook(bookId);


		    if(m!=null && b!=null)
		    {

		        // Book already issued आहे का check
		        if(b.isStatus())
		        {
		            m.reserveBook(b);

		            return true;
		        }
		    } 
		return false;
	}
	@Override
	public void showBookHistory(int memId) {
		 MemberModel m=this.getMember(memId);

		    if(m!=null)
		    {
		        BookModel history[]=m.getHistory();

		        System.out.println("BOOK HISTORY");
		        System.out.println("----------------");

		        for(BookModel b:history)
		        {
		            if(b!=null)
		            {
		                System.out.println(
		                b.getId()+"\t"+
		                b.getName()+"\t"+
		                b.getAuthor()+"\t"+
		                b.getPrice());
		            }
		        }
		    }
		    else
		    {
		        System.out.println("Member Not Found");
		    }
		
	}

}
