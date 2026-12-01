<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<c:choose>
    <c:when test="${result > 0}">
        <h1>메모 저장 성공</h1>
    </c:when>

    <c:otherwise>
        <h1>메모 저장 실패</h1>
    </c:otherwise>
</c:choose>

</body>
</html>