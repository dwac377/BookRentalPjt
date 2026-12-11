package com.office.library.admin.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminMemberService {
	
	final private String CLASS_NAME = "[AdminMemberService] ";

	final private AdminMemberDao adminMemberDao;
	final private PasswordEncoder passwordEncoder;
	
	final static int CRATE_ADMIN_ACCOUNT_SUCCESS = 0;
	final static int CRATE_ADMIN_ACCOUNT_FALL = 1;
	final static int IS_ALREADY_EXIST = -1;
	
	@Autowired
	public AdminMemberService(AdminMemberDao adminMemberDao, PasswordEncoder passwordEncoder) {
		this.adminMemberDao = adminMemberDao;
		this.passwordEncoder = passwordEncoder;
	}
	
	
	public int createAccountConfirm(AdminMemberDto dto) {
		
		boolean isMember = adminMemberDao.isAdminMember(dto.getA_m_id());
		
		System.out.println(CLASS_NAME.concat("createAccountConfirm()"));
		
		int result = 0;
		
		if (!isMember) {
			
//			비밀번호 암호화
			String encodedPassword = passwordEncoder.encode(dto.getA_m_pw());
			dto.setA_m_pw(encodedPassword);
			
			result = adminMemberDao.insertAdminAccount(dto);
			
			if (result > 0) {
				System.out.println("crate admin account success");
				return CRATE_ADMIN_ACCOUNT_SUCCESS;
			} else {
				System.out.println("crate admin account fall");
				return CRATE_ADMIN_ACCOUNT_FALL;
			}
		} else {
			System.out.println("id is already exist");
			return IS_ALREADY_EXIST;
		}
		
	}

}
