<%@ page language="java" contentType="text/html; charset=UTF-8"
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

<c:choose>
    <c:when test="${result <= 0}">
        <h1>메모 저장 실패</h1>
        <a class="memo_write_link"
           href="${pageContext.request.contextPath}/memo_write_form.memo">
            다시 작성하기
        </a>
        
    </c:when>
</c:choose>

    </div>
</section>

<jsp:include page="../include/footer.jsp" />
</body>
</html>