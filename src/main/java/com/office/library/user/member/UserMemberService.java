package com.office.library.user.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.office.library.book.BookDto;

@Service
public class UserMemberService implements IUserMemberService{
	
	final private String CLASS_NAME = "[UserMemberService]";
	
	final private UserMemberDao dao;
	final private PasswordEncoder encoder;
	final private JavaMailSenderImpl javaMailSenderImpl;
	
//	생성자 주입
	@Autowired
	public UserMemberService(
			UserMemberDao dao, 
			PasswordEncoder encoder, 
			JavaMailSenderImpl javaMailSenderImpl) {
		this.dao = dao;
		this.encoder = encoder;
		this.javaMailSenderImpl = javaMailSenderImpl;
	}
	
	public int createAccountConfirm(UserMemberDto dto) {
		System.out.println(CLASS_NAME.concat("UserMemberDto()"));
		
		boolean isMember = dao.isUserMember(dto.getU_m_id());
		
		int result = -1;
		
		if (!isMember) {
			
			String enPassword = encoder.encode(dto.getU_m_pw());
			dto.setU_m_pw(enPassword);
			result = dao.insertNewMember(dto);
			
			
			if (result > 0) {
				result = USER_ACCOUNT_SUCCESS;
			}
			
		} else {
			result = USER_ACCOUNT_FALL;
		}
		
		return result;
	}

	@Override
	public String loginConfire(UserMemberDto dto) {
		
		UserMemberDto selectedUserMemberDto =
				dao.selectUserByUMId(dto.getU_m_id());
		
		if (selectedUserMemberDto != null) {
			if(encoder.matches(dto.getU_m_pw(), selectedUserMemberDto.getU_m_pw())) {
				System.out.println("로그인 성공");
				
				return selectedUserMemberDto.getU_m_id();
			} else {
				System.out.println("로그인 실패");
			}
		} else {
			System.out.println("로그인 실패");
		}
		return null;
	}

	public int getUserMemberNo(String u_m_id) {
		
		UserMemberDto selectedUserMemberDto = 
				dao.selectUserByUMId(u_m_id);
		
		return selectedUserMemberDto.getU_m_no();
	}



}
