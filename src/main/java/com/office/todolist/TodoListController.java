package com.office.todolist;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("*.lis")
public class TodoListController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public TodoListController() {
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String requestURI = request.getRequestURI();
        String contextPath = request.getContextPath();
        String command = requestURI.substring(contextPath.length());

        TodoListService todoListService = null;
        String nextPage = null;

        switch (command) {

        case "/Create_todolist_form.lis":

            nextPage = generateView("list_write_form");

            break;

        case "/todolist_write_confirm.lis":

            todoListService = new TodoListService(new TodoListDao());

            int resultForWrite =
                    todoListService.writeNewTodoList(request, response);

            // 등록 결과 전달
            request.setAttribute("writeResult", resultForWrite);

            // 등록된 목록 다시 조회
            todoListService.getMyList(request, response);

            // 목록 페이지로 이동
            nextPage = generateView("list_view_form");

            break;

        case "/list_view.lis":

            todoListService = new TodoListService(new TodoListDao());

            todoListService.getMyList(request, response);

            nextPage = generateView("list_view_form");

            break;

        case "/todolist_modify_form.lis":

            todoListService = new TodoListService(new TodoListDao());

            TodoListDto todoDto =
                    todoListService.getTodoList(request, response);

            // 수정할 목록이 존재하는지 확인
            if (todoDto != null) {

                nextPage = generateView("list_modify_form");

            } else {

                response.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;

            }

            break;

        case "/todolist_modify_confirm.lis":

            todoListService = new TodoListService(new TodoListDao());

            int resultForModify =
                    todoListService.modifyTodoList(request, response);

            // 수정 결과 전달
            request.setAttribute("modifyResult", resultForModify);

            // 수정된 목록 다시 조회
            todoListService.getMyList(request, response);

            nextPage = generateView("list_view_form");

            break;

        case "/todolist_delete_confirm.lis":

            todoListService = new TodoListService(new TodoListDao());

            int resultForDelete =
                    todoListService.deleteTodoList(request, response);

            // 삭제 결과 전달
            request.setAttribute("deleteResult", resultForDelete);

            // 삭제된 목록 다시 조회
            todoListService.getMyList(request, response);

            nextPage = generateView("list_view_form");

            break;
            
        case "/todolist_checkbox_update.lis":

            todoListService = new TodoListService(new TodoListDao());

            int resultForCheckBox =
                    todoListService.updateCheckBox(request, response);

            if (resultForCheckBox > 0) {
                response.setStatus(HttpServletResponse.SC_OK);
            } else {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            }

            return;

        default:

            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;

        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher(nextPage);

        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        doGet(request, response);
    }

    private String generateView(String viewName) {

        return "view/todolist/" + viewName + ".jsp";

    }

}
