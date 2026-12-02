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

			<!-- 등록 결과 메시지 -->
			<c:if test="${not empty writeResult}">
			    <c:choose>
			        <c:when test="${writeResult > 0}">
			            <script>
			                alert("TO-DO LIST 등록이 완료되었습니다.");
			            </script>
			        </c:when>
			        <c:otherwise>
			            <script>
			                alert("TO-DO LIST 등록에 실패했습니다.");
			            </script>
			        </c:otherwise>
			    </c:choose>
			</c:if>

			<!-- 수정 결과 메시지 -->
			<c:if test="${not empty modifyResult}">
			    <c:choose>
			
			        <c:when test="${modifyResult > 0}">
			            <script>
			                alert("TO-DO LIST 수정이 완료되었습니다.");
			            </script>
			        </c:when>
			
			        <c:otherwise>
			            <script>
			                alert("TO-DO LIST 수정에 실패했습니다.");
			            </script>
			        </c:otherwise>
			
			    </c:choose>
			</c:if>

			<!-- 삭제 결과 메시지 -->
			<c:if test="${not empty deleteResult}">
			    <c:choose>
			
			        <c:when test="${deleteResult > 0}">
			            <script>
			                alert("TO-DO LIST 삭제가 완료되었습니다.");
			            </script>
			        </c:when>
			
			        <c:otherwise>
			            <script>
			                alert("TO-DO LIST 삭제에 실패했습니다.");
			            </script>
			        </c:otherwise>
			
			    </c:choose>
			</c:if>

            <article>
                <div class="article_warp">

                    <table>
                        <thead>
                            <tr>
                                <th>할 일 목록</th>
                                <th>완료</th>
                                <th>관리</th>
                            </tr>
                        </thead>

                        <tbody>
                            <c:forEach var="item" items="${myList}">
                                <tr>
                                    <td>${item.listWord}</td>

                                    <td>
                                        <input class="todo-checkbox"
                                               type="checkbox"
                                               data-list-no="${item.listNo}"
                                               <c:if test="${item.checkBox == true}">
                                                   checked
                                               </c:if>
                                        >
                                    </td>

                                    <td class="btn_area">

                                        <!-- 수정 버튼 -->
                                        <a class="btn_modify"
                                           href="<%= request.getContextPath() %>/todolist_modify_form.lis?listNo=${item.listNo}">
                                            수정
                                        </a>

                                        <!-- 삭제 버튼 -->
                                        <a class="btn_delete"
                                           href="<%= request.getContextPath() %>/todolist_delete_confirm.lis?listNo=${item.listNo}">
                                            삭제
                                        </a>

                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>

                </div>
            </article>

        </div>
    </section>

    <jsp:include page="../include/footer.jsp" />

</body>
</html>
