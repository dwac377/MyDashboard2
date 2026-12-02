package com.office.diary;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class DiaryService {

	final private DiaryDao diaryDao;
	
	public DiaryService(DiaryDao diaryDao) {
		this.diaryDao = diaryDao;
	}

	public int writeNewDiary(HttpServletRequest request, HttpServletResponse response) {
		
		String diaryWord = request.getParameter("diaryWord");
		
		HttpSession session = request.getSession();
		String signinedMemberId = String.valueOf(session.getAttribute("signinedMemberId"));
		
		DiaryDto diaryDto = new DiaryDto(diaryWord, signinedMemberId);
		
		int result = diaryDao.insertNewDiary(diaryDto);
		
		return result;
		
	}

	public List<DiaryDto> getMyDiaries(HttpServletRequest request, HttpServletResponse response) {
		
		String signInedMemberId = String.valueOf(request.getSession().getAttribute("signinedMemberId"));
		
		List<DiaryDto> myDiaries = diaryDao.selectDiariesByMemId(signInedMemberId);
		
		request.setAttribute("myDiaries", myDiaries);
		
		return myDiaries;
		
	}

	public int DeleteDiary(HttpServletRequest request, HttpServletResponse response) {

	    String signInedMemberId = String.valueOf(
	        request.getSession().getAttribute("signinedMemberId")
	    );

	    int diaryNo = Integer.parseInt(request.getParameter("diaryNo"));

	    int result = diaryDao.deleteDiary(diaryNo, signInedMemberId);

	    return result;
	}

	public int Delete(HttpServletRequest request, HttpServletResponse response) {
		
		String signInedMemberId = String.valueOf(
		        request.getSession().getAttribute("signinedMemberId"));
		
		int diaryNo = Integer.parseInt(request.getParameter("diaryNo"));
		
		int result = diaryDao.deleteDiary(diaryNo, signInedMemberId);
		
		if (result > 0) {
	        System.out.println("[MemberService] DELETE SUCCESS!!");
	    } else {
	        System.out.println("[MemberService] DELETE FAIL!!");
	    }
	    
	    return result;
	}
	
}