package org.techhub.repository;

import org.techhub.model.MemberModel;

public interface MemberRepository {

	public boolean isAddNewMember(MemberModel model);
	public MemberModel[] getAllMembers();
	public boolean removeMember(int id);
}
