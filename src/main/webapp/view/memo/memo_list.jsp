
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">

    <jsp:include page="../include/title.jsp" />

    <link href="${pageContext.request.contextPath}/res/css/memo/memo.css"
          rel="stylesheet" type="text/css">

</head>
<body>

    <jsp:include page="../include/header.jsp" />

    <jsp:include page="../include/nav.jsp" />

    <section>
        <div class="section_wrap">

            <h1>메모 목록</h1>

            <c:choose>

                <c:when test="${empty memoDtos}">
                    <p>작성한 메모가 없습니다.</p>
                </c:when>

                <c:otherwise>

                    <table class="memo_table">

                        <thead>
                            <tr>
                                <th>메모 번호</th>
                                <th>메모 제목</th>
                                <th>메모 작성일</th>
                            </tr>
                        </thead>

                        <tbody>

                            <c:forEach var="memoDto" items="${memoDtos}">

                                <tr>
                                    <td>${memoDto.memoNo}</td>
                                    <td>
                                        <c:out value="${memoDto.memoTitle}" />
                                    </td>
                                    <td>${memoDto.memoRegDate}</td>
                                </tr>

                            </c:forEach>

                        </tbody>

                    </table>

                </c:otherwise>

            </c:choose>

            <a class="memo_write_link"
               href="${pageContext.request.contextPath}/memo_write_form.memo">
                메모 쓰기
            </a>

        </div>
    </section>

    <jsp:include page="../include/footer.jsp" />

</body>
</html>
