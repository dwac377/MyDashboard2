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
		String signinedMemId = String.valueOf(session.getAttribute("signinedMemId"));
		
		DiaryDto diaryDto = new DiaryDto(diaryWord, signinedMemId);
		
		int result = diaryDao.insertNewDiary(diaryDto);
		
		return result;
		
	}

	public List<DiaryDto> getMyDiaries(HttpServletRequest request,HttpServletResponse response) {

		    String signinedMemId =(String) request.getSession().getAttribute("signinedMemId");

		    System.out.println("로그인 회원 ID: " + signinedMemId);

		    List<DiaryDto> myDiaries = diaryDao.selectDiariesByMemId(signinedMemId);

		    request.setAttribute("myDiaries", myDiaries);

		    return myDiaries;
		}

	public int DeleteDiary(HttpServletRequest request, HttpServletResponse response) {

	    String signInedMemId = String.valueOf(
	        request.getSession().getAttribute("signinedMemId")
	    );

	    int diaryNo = Integer.parseInt(request.getParameter("diaryNo"));

	    int result = diaryDao.deleteDiary(diaryNo, signInedMemId);

	    return result;
	}

	public int Delete(HttpServletRequest request, HttpServletResponse response) {
		
		String signInedMemId = String.valueOf(
		        request.getSession().getAttribute("signinedMemId"));
		
		int diaryNo = Integer.parseInt(request.getParameter("diaryNo"));
		
		int result = diaryDao.deleteDiary(diaryNo, signInedMemId);
		
		if (result > 0) {
	        System.out.println("[MemberService] DELETE SUCCESS!!");
	    } else {
	        System.out.println("[MemberService] DELETE FAIL!!");
	    }
	    
	    return result;
	}
	
}