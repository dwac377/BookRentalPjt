package com.office.library.admin.member;

import java.security.SecureRandom;
import java.util.Date;
import java.util.List;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public interface IAdminMemberService  {
	
	public int createAccountConfirm(AdminMemberDto dto);


	public String loginConfirm(AdminMemberDto dto);
	
	public List<AdminMemberDto> listupAdmin();


	public void setAdminApproval(int a_m_no);


	public AdminMemberDto midifyAccountForm(String a_m_id);


	public int modifyAccountConfirm(AdminMemberDto dto);

	public int findPasswordConfirm(AdminMemberDto dto);
	

}
