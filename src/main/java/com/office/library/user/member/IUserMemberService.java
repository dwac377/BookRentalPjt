package com.office.library.user.member;

public interface IUserMemberService {
	
	final static public int USER_ACCOUNT_ALREADY_EXIST = 0;
	final static public int USER_ACCOUNT_SUCCESS = 1;
	final static public int USER_ACCOUNT_FALL =-1;
	
	int createAccountConfirm(UserMemberDto dto);

	String loginConfire(UserMemberDto dto);
}
