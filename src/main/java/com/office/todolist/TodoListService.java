package com.office.todolist;

import java.util.List;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class TodoListService {

	final private TodoListDao todoListDao;
	
	public TodoListService(TodoListDao todoListDao) {		
		this.todoListDao = todoListDao;
		
	}

	public int writeNewTodoList(HttpServletRequest request, HttpServletResponse response) {
		
		String listWord = request.getParameter("listWord");
		
		HttpSession session = request.getSession();
		String SignedMemberId = String.valueOf(session.getAttribute("signinedMemberId"));
		
		TodoListDto todoListDto = new TodoListDto(listWord, SignedMemberId);
		
		int result = todoListDao.insertNewTodoList(todoListDto);
		
		return result;
	}

	public List<TodoListDto> getMyList(HttpServletRequest request, HttpServletResponse response) {
		
		String signinedMemberId = String.valueOf(request.getSession().getAttribute("signinedMemberId"));
		
		List<TodoListDto> myList = todoListDao.selectListByMemId(signinedMemberId);
		
		request.setAttribute("myList", myList);
		
		return myList;
	}

	public TodoListDto getTodoList(HttpServletRequest request, HttpServletResponse response) {
		
		int listNo = Integer.parseInt(request.getParameter("listNo"));

        String signinedMemberId = String.valueOf(
                request.getSession().getAttribute("signinedMemberId"));

        TodoListDto todoListDto =
                todoListDao.selectTodoListByListNo(listNo, signinedMemberId);

        request.setAttribute("todoDto", todoListDto);

        return todoListDto;
	}

	public int modifyTodoList(HttpServletRequest request, HttpServletResponse response) {

	    int listNo = Integer.parseInt(request.getParameter("listNo"));
	    String listWord = request.getParameter("listWord");

	    HttpSession session = request.getSession();
	    String signinedMemberId = String.valueOf(session.getAttribute("signinedMemberId"));

	    TodoListDto todoListDto = new TodoListDto(listWord, signinedMemberId);
	    todoListDto.setListNo(listNo);

	    int result = todoListDao.updateTodoList(todoListDto);

	    return result;
	}

	public int deleteTodoList(HttpServletRequest request, HttpServletResponse response) {
	
	    int listNo = Integer.parseInt(request.getParameter("listNo"));

	   
	    HttpSession session = request.getSession();
	    String signinedMemberId = String.valueOf(session.getAttribute("signinedMemberId"));

	    int result = todoListDao.deleteTodoList(listNo, signinedMemberId);

	    return result;
	}

	public int updateCheckBox(HttpServletRequest request, HttpServletResponse response) {

	    int listNo = Integer.parseInt(request.getParameter("listNo"));
	    boolean checkBox = Boolean.parseBoolean(request.getParameter("checkBox"));

	    HttpSession session = request.getSession();
	    String signinedMemberId =
	            String.valueOf(session.getAttribute("signinedMemberId"));

	    int result = todoListDao.updateCheckBox(
	            listNo, checkBox, signinedMemberId
	    );

	    return result;
	}
	
	
	
}
