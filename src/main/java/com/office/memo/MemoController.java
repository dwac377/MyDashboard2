package com.office.memo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.office.member.MemberDao;
import com.office.member.MemberService;


@WebServlet("*.memo")
public class MemoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public MemoController() {
        
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		MemoService memoService = null;
		String nextPage = null;
		
		switch(command) {
		
		case "/memo_home.memo" :
			
			nextPage = generateView("memo_home");
			
			break;
		
		case "/memo_write_form.memo" :
			nextPage = generateView("memo_write_form");
			
			break;
			
		case "/memo_write_confirm.memo" :
			
			memoService = new MemoService(new MemoDao());
			
			int memoWriteresult = memoService.insertMemo(request, response);
			
			if (memoWriteresult > 0) {
				
				response.sendRedirect(contextPath + "/memo_list.memo");
				return;
			}

			request.setAttribute("result", memoWriteresult);
			
			nextPage = generateView("memo_write_confirm");
			
			break;
			
		case "/memo_list.memo" :
			
			memoService = new MemoService(new MemoDao());
			
			List<MemoDto> memoDtos = memoService.getMemoList(request, response);
			
			request.setAttribute("memoDtos", memoDtos);
			
			nextPage = generateView("memo_list");
			
			break;
			
		case "/memo_delete.memo":

		    // Service 객체 생성 및 DAO 주입
		    memoService = new MemoService(new MemoDao());

		    // 메모 삭제 요청 및 결과 반환
		    int result = memoService.memoDelete(request, response);

		    if (result > 0) {

		        // 삭제 성공 시 메모 목록을 다시 요청 
		    	// sendRedirect 지정된 URL로 새 요청을 보내는 메서드
		        response.sendRedirect(contextPath + "/memo_list.memo");

		        // Dispatcher가 실행되지 않도록 메서드 종료
		        return;

		    } else if (result == 0) {

		        response.sendError(404, "삭제할 메모가 없습니다.");
		        return;

		    } else {

		        response.sendError(500, "메모 삭제 실패");
		        return;
		    }
		    
		case "/memo_modify.memo" : {
			
			memoService = new MemoService(new MemoDao());
			
			int modifyResult = memoService.modifyMemoByMemIdAndMemoNo(request, response);
			
		    if (modifyResult > 0) {

		        // 삭제 성공 시 메모 목록을 다시 요청 
		    	// sendRedirect 지정된 URL로 새 요청을 보내는 메서드
		        response.sendRedirect(contextPath + "/memo_list.memo");

		        // Dispatcher가 실행되지 않도록 메서드 종료
		        return;

		    } else if (modifyResult == 0) {

		        response.sendError(404, "수정할 메모가 없습니다.");
		        return;

		    } else {

		        response.sendError(500, "메모 수정 실패");
		        return;
		    }
			
		}
		    
		}
		
		
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		
	}
	

	
	private String generateView(String viewName) {
		return "view/memo/" + viewName + ".jsp";
		
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}

}
