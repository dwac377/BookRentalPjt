package com.office.library.book.admin.util;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {
	
	final private String CLASS_NAME = "[UploadFileService]";
	
	public String upload(MultipartFile file) {
		
		System.out.println(CLASS_NAME.concat("upload()"));
		
		boolean result = false;
		
//		file 저장
		String fileOriName = file.getOriginalFilename(); // 파일 이름 그대로
		String fileExtension = fileOriName.substring(
				fileOriName.lastIndexOf("."), fileOriName.length());
		
		File uploadDir = new File("/home/dwac377/songPjt/img");
		
		UUID uuid = UUID.randomUUID(); // uuid 파일명 생성
		String uniqueName = uuid.toString().replace("-", ""); // 심미적 요소를 위한 uuid에서 - 빼기
		
		File saveFile = new File(uploadDir, uniqueName + fileExtension);
		
		if (!uploadDir.isDirectory() && !uploadDir.mkdirs() && !uploadDir.isDirectory())
			return null;
		
		try {
			
			file.transferTo(saveFile);
			result = true;
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		if (result == true) {
			
			System.out.println(CLASS_NAME.concat("파일 업로드 성공"));
			return uniqueName + fileExtension;
			
		} else {
			
			System.out.println(CLASS_NAME.concat("파일 업로드 실패"));
			return null;
			
		}
				
	}

}
