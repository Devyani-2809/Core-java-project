package org.techhub.repository;

import org.techhub.model.MemberModel;

public class MemberRepositoryImp1 implements MemberRepository{

	private static MemberModel memDatabase[];
	private static int index=0;
	public MemberRepositoryImp1()
	{
		if(memDatabase==null)
	    {
	        memDatabase=new MemberModel[3];
	    }
	}
	@Override
	public boolean isAddNewMember(MemberModel model) {
		// TODO Auto-generated method stub
		if(index<3) {
		model.setId(index+1);	
		memDatabase[index]=model;
		index=index+1;
		return true;
		}
		else
		{
			return false;
		}
			
	}
	@Override
	public MemberModel[] getAllMembers() {
		
		return memDatabase;
	}
	@Override
	public boolean removeMember(int id) {


	    for (int i = 0; i < memDatabase.length; i++) {

	        if (memDatabase[i] != null &&
	            memDatabase[i].getId() == id) {

	            memDatabase[i] = null;

	            return true;
	        }
	    } 
		return false;
	}

}
