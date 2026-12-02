
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <jsp:include page="../include/title.jsp" />
    <link href="./res/css/todolist/todolist.css" rel="stylesheet">
    <jsp:include page="../include/js/todolist.jsp" />
</head>
<body>
    <jsp:include page="../include/header.jsp" />
    <jsp:include page="../include/nav.jsp" />

    <section>
        <div class="section_wrap">
            <h1>TO-DO LIST</h1>
            <br>

            <article>
                <div class="article_warp">
                    <form
                        class="write_form"
                        action="<%= request.getContextPath() %>/todolist_write_confirm.lis"
                        name="write_form"
                        method="POST">

                        <table>
                            <thead>
                                <tr>
                                    <th>할 일 목록 작성</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>
                                        <input
                                            class="basic_input"
                                            type="text"
                                            name="listWord"
                                            placeholder="Input to-do list!!">
                                    </td>
                                </tr>
                            </tbody>
                        </table>

                        <div class="write_btn_area">
                            <input
                                class="basic_button"
                                type="button"
                                value="WRITE"
                                onclick="writeForm();">

                            <input
                                class="basic_button"
                                type="reset"
                                value="RESET">
                        </div>
                    </form>
                </div>
            </article>
        </div>
    </section>

    <jsp:include page="../include/footer.jsp" />
</body>
</html>