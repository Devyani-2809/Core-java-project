package org.techhub.service;

import org.techhub.service.MemberService;
import org.techhub.service.MemberServiceImp1;
import org.techhub.model.MemberModel;

public interface MemberService {
	public boolean isAddNewMember(MemberModel model);

	public void showMembers();

	public boolean isAllocateBook(int bookId, int memId);

	public boolean returnBook(int bookId, int memId);

	public boolean reserveBook(int bookId, int memId);

	public void showBookHistory(int memId);

	public void showMemberWiseBookDetail();

	public boolean removeMember(int id);

	MemberService memService = new MemberServiceImp1();
}
