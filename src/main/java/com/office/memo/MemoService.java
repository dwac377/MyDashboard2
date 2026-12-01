package com.office.memo;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class MemoService {
	
	final MemoDao memoDao;

	public MemoService(MemoDao memoDao) {
		this.memoDao = memoDao;
	}

	public int insertMemo(HttpServletRequest request, HttpServletResponse response) {
		
		String memoTitle = request.getParameter("memoTitle");
		String memoWriteForm = request.getParameter("memoContent");
		
		String memId = (String) request.getSession()
                .getAttribute("signinedMemId");
		
		if (memId == null) return -1;
		
		MemoDto dto = new MemoDto(memoTitle, memoWriteForm);
		dto.setMemId(memId);
		
		int result = memoDao.insertNewMemo(dto);
		
		if (result > 0) {
			
			System.out.println("[MemoService] 메모 저장 성공");
			
		} else if (result < 0) {
			
			System.out.println("[MemoService] db문제");
		} else {
			
			System.out.println("[MemoService] 메모 저장 실패");
		}
		
		
		return result;
	}


	public List<MemoDto> getMemoList(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		String memId = (String) session.getAttribute("signinedMemId");
		
		List<MemoDto> memoDtos = memoDao.selectMemosByMemId(memId);
		
		return memoDtos;
	}

	public int memoDelete(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession();
		String memId = (String) session.getAttribute("signinedMemId");
		
		int memoNo = Integer.parseInt(request.getParameter("memoNo"));
		
		
		int result = memoDao.memoDeleteByMemIdAndMemoNo(memId, memoNo);
		
		if (result > 0) {
			
			System.out.println("[MemoService] 삭제 완료");
		} else {
			
			System.out.println("[MemoService] 삭제 실패");
		}
		
		return result;
	}


	


	
	

}
