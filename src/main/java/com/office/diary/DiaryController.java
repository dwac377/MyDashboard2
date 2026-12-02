package com.office.diary;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.office.member.MemberDao;
import com.office.member.MemberService;


@WebServlet("*.diary")
public class DiaryController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public DiaryController() {
        super();
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String requestURI = request.getRequestURI();
		String contextPath = request.getContextPath();
		String command = requestURI.substring(contextPath.length());
		
		DiaryService diaryService = null;
		String nextPage = null;
		
		switch (command) {
		case "/write_form.diary":
			
			nextPage = generateView("write_form");
			
			break;
			
		case "/write_confirm.diary":
			
			diaryService = new DiaryService(new DiaryDao());
			int resultForWrite = diaryService.writeNewDiary(request, response);
			
			if (resultForWrite > 0) {
				nextPage = generateView("write_ok");
				
			} else {
				nextPage = generateView("write_ng");
				
			}
			
			break;
			
		case "/list.diary":
			
			diaryService = new DiaryService(new DiaryDao());
			List<DiaryDto> myDiaries = diaryService.getMyDiaries(request, response);
			
			nextPage = generateView("list");
			
			break;
			
		case "/delete.diary":

			
			diaryService = new DiaryService(new DiaryDao());
			
			diaryService.DeleteDiary(request, response);
			
			nextPage = generateView("delete");
					
			break;
		
		case "/delete_confirm.diary":
			
			diaryService = new DiaryService(new DiaryDao());
			int resultForDelete = diaryService.Delete(request, response);
			
			if (resultForDelete > 0) {
				nextPage = generateView("delete_ok");
				
			} else {
				nextPage = generateView("delete_ng");
				
			}
			
			break;
			
		}
		
		RequestDispatcher dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		doGet(request, response);
	}
	
	private String generateView(String viewName) {
		return "view/diary/" + viewName + ".jsp";
	}

}