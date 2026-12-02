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

            <h1>TO-DO LIST 수정</h1>
            <br>

            <article>
                <div class="article_warp">

                    <form name="modify_form"
                          action="${pageContext.request.contextPath}/todolist_modify_confirm.lis"
                          method="post">

                        <!-- 수정할 목록 번호 -->
                        <input type="hidden"
                               name="listNo"
                               value="${todoDto.listNo}">

                        <table>
                            <thead>
                                <tr>
                                    <th>할 일 목록 수정</th>
                                </tr>
                            </thead>

                            <tbody>
                                <tr>
                                    <td>
                                        <input type="text"
										       name="listWord"
										       value="<c:out value='${todoDto.listWord}'/>">
                                    </td>
                                </tr>
                            </tbody>
                        </table>

                        <div class="modify_btn_area">

                            <button class="btn_modify"
                                    type="button"
                                    onclick="modifyForm()">
                                수정 완료
                            </button>

                            <a class="btn_delete"
                               href="${pageContext.request.contextPath}/list_view.lis">
                                취소
                            </a>

                        </div>

                    </form>

                </div>
            </article>

        </div>
    </section>

    <jsp:include page="../include/footer.jsp" />

</body>
</html>
