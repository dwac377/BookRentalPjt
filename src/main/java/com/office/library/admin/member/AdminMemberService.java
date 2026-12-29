package com.office.library.admin.member;

import java.security.SecureRandom;
import java.util.Date;
import java.util.List;

import javax.mail.internet.MimeMessage;

import org.springframework.lang.NonNull;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminMemberService implements IAdminMemberService{
	
	final private String CLASS_NAME = "[AdminMemberService] ";

	final private AdminMemberDao adminMemberDao;
	final private PasswordEncoder passwordEncoder;
	
	final static int CRATE_ADMIN_ACCOUNT_SUCCESS = 0;
	final static int CRATE_ADMIN_ACCOUNT_FALL = 1;
	final static int IS_ALREADY_EXIST = -1;
	
	final private JavaMailSenderImpl impl;
	
//	@Autowired
//	public AdminMemberService(AdminMemberDao adminMemberDao,
//				PasswordEncoder passwordEncoder,
//				JavaMailSenderImpl impl) {
//		
//		this.adminMemberDao = adminMemberDao;
//		this.passwordEncoder = passwordEncoder;
//		this.impl = impl;
//	}
	
	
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


	public String loginConfirm(AdminMemberDto dto) {
		System.out.println(CLASS_NAME.concat("loginConfirm()"));
		
		AdminMemberDto selectedAdinMemberDto = 
				adminMemberDao.selectAdminByAMid(dto.getA_m_id());
		
		if (selectedAdinMemberDto != null 
				&&
				passwordEncoder.matches(
						dto.getA_m_pw(),selectedAdinMemberDto.getA_m_pw())) {
				
				System.out.println(CLASS_NAME.concat("login success"));
				
				return selectedAdinMemberDto.getA_m_id();
			
		} else {
			
			System.out.println(CLASS_NAME.concat("login fall"));
			return null;
		}
		
	}


	public List<AdminMemberDto> listupAdmin() {
		System.out.println(CLASS_NAME.concat("listupAdmin()"));
		
		List<AdminMemberDto> adminMemberDtos = adminMemberDao.selectAdmins();
		return adminMemberDtos;
	}


	public void setAdminApproval(int a_m_no) {
		
		System.out.println(CLASS_NAME.concat("setAdminApproval()"));
		
		int result = adminMemberDao.updateAdminApproval(a_m_no);
		
		if (result > 0) {
			System.out.println("관리자 권한 승인 완료");
		} else {
			System.out.println("관리자 권한 승인 실패");
		}
		
	}


	public AdminMemberDto midifyAccountForm(String a_m_id) {
		
		System.out.println(CLASS_NAME.concat("midifyAccountForm()"));
		
		AdminMemberDto selectedAdminMembetDto =
				adminMemberDao.selectAdminMemberByAMid(a_m_id);
		
		return selectedAdminMembetDto;
	}


	public int modifyAccountConfirm(AdminMemberDto dto) {
		System.out.println(CLASS_NAME.concat("modifyAccountConfirm()"));
		
//		비밀번호 암호화
		String encodedPassword = passwordEncoder.encode(dto.getA_m_pw());
		dto.setA_m_pw(encodedPassword);
		
		return adminMemberDao.updateMemberByAMNo(dto);
	}


	public int findPasswordConfirm(AdminMemberDto dto) {
		
		System.out.println(CLASS_NAME.concat("findPasswordConfirm()"));
		
//		1. ID, NAME, MAIL을 통해 인증(authentication)
		AdminMemberDto authenticationMemberDto = 
				adminMemberDao.selectAdminMidAndMNameAndMMail(
											dto.getA_m_id(),
											dto.getA_m_name(),
											dto.getA_m_mail());
		int result = 0;
		
//		2. 새 비밀번호 생성 및 db 저장
		if (authenticationMemberDto != null) {

			String newPassword = createNewPassword();
			result = adminMemberDao.updatePassword(dto.getA_m_id(), 
								passwordEncoder.encode(newPassword));
			
			if (result > 0) {
//				4. 사용자한테 새 비번 메일 전송
				sebdVewPasswordByMail(authenticationMemberDto.getA_m_mail(), newPassword);
				return result;
			}
			
			
		} 
		


		

		
		return result;
	}
	
	private String createNewPassword() {
		
		System.out.println(CLASS_NAME.concat("createNewPassword()"));
		
		char[] chars = new char[] {
				'1', '2', '3', '4', '5', '6', '7', '8', '9',
				'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M',
				'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z',
				'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm',
				'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'
		};
		
		
		StringBuffer stringBuffer = new StringBuffer();
//		난수 생성
		SecureRandom random = new SecureRandom();
		random.setSeed(new Date().getTime());
		
		int index = 0;
		int length = chars.length;
		
		for (int i = 0; i < 8; i++) {
			
			index = random.nextInt(length);
			if (index % 2 == 0) {
//				만약 짝수라면 생성된 난수 대문자로 변환
				stringBuffer.append(String.valueOf(chars[index]).toUpperCase());
			} else {
//				홀수라면 소수 변환
				stringBuffer.append(String.valueOf(chars[index]).toLowerCase());
			}
			
		}
		
		return stringBuffer.toString();
	}
	
	private void sebdVewPasswordByMail(String toMailAddr, String newPassword) {
		
		System.out.println(CLASS_NAME.concat("sebdVewPasswordByMail()"));
		
		final MimeMessagePreparator mimeMessagePreparator = new MimeMessagePreparator() {
//	         익명 클래스
	         @Override
	         public void prepare(@NonNull MimeMessage mimeMessage) throws Exception {
	            final MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
	            mimeMessageHelper.setTo("thdxovud321@gmail.com");
//	            mimeMessageHelper.setTo(toMailAddr);
	            mimeMessageHelper.setSubject("[한국 도서관] 새 비밀번호 안내입니다.");
	            mimeMessageHelper.setText("새 비밀번호 : " + newPassword, true);
	            
	         }
	         
	      };
		impl.send(mimeMessagePreparator);
	}

}
