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
		
	    // 현재 세션이 있으면 반환, 없으면 null을 반환한다.
	    HttpSession session = request.getSession(false);

	    // 세션이 존재하지 않으면 작업 중단
	    if (session == null) return -1;
	    
//		세션에서 getAttribute를 통해 세션 내부에 저장된 객체를 반환받는다
//	    이렇게 반환 받은 객체는 오브젝트 타입이라 형변환을 해서 사용한다
//	    "signinedMemId"에는 로그인된 id 값이 담겨있다.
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

	public int modifyMemoByMemIdAndMemoNo(HttpServletRequest request, HttpServletResponse response) {
		
		HttpSession session = request.getSession(false);
		
		if (session == null) return -1;
		
		String memoTitle = request.getParameter("memoTitle");
		String memoWriteForm = request.getParameter("memoContent");
		
		String memId = (String) session.getAttribute("signinedMemId");
		int memoNo = Integer.parseInt(request.getParameter("memoNo"));
		
		MemoDto dto = new MemoDto(memoNo, memId, memoTitle, memoWriteForm);
		

		
		int result = memoDao.memModifyByMemIdAndMemoNo(dto);
		
		if (result > 0) {
			
			System.out.println("[MemoService] 수정 성공");
		} else {
			
			System.out.println("[MemoService] 수정 실패");
		}
		
		return result;
		
	}


	


	
	

}
