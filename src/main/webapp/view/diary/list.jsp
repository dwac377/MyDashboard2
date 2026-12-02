<%@page import="com.office.diary.DiaryDto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />

<link href="./res/css/diary/diary.css" rel="stylesheet" type="text/css">

<jsp:include page="../include/js/diary.jsp" />

</head>
<body>

	<jsp:include page="../include/header.jsp" />

	<jsp:include page="../include/nav.jsp" />
	
	<section>
	
		<div class="section_wrap">
			
			<h3>THIS PAGE IS MY DIARIES.</h3>
			<br>
			
			<table border="1">
				<thead>
					<tr>
						<th>diaryNO</th>
						<th>diaryWord</th>
						<th>diaryRegDate</th>
						<th>diaryModDate</th>
						<th>memId</th>
						<th>memPw</th>
						<th>memMail</th>
						<th>memPhone</th>
					</tr>
				</thead>
				<tbody>
				
					<c:forEach var="diary" items="${myDiaries}">
						<tr>
							<td>${diary.diaryNo}</td>
							<td>${diary.diaryWord}</td>
							<td>${diary.diaryRegDate}</td>
							<td>${diary.diaryModDate}</td>
							<td>${diary.memId}</td>
							<td>${diary.memPw}</td>
							<td>${diary.memMail}</td>
							<td>${diary.memPhone}</td>
						</tr>
					</c:forEach>
					 
				</tbody>
			</table>
			
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>