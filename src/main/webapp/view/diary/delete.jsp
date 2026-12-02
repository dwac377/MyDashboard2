<%@page import="com.office.diary.DiaryDto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />

<link href="./res/css/member/signup_form.css" rel="stylesheet" type="text/css">

<jsp:include page="../include/js/diary.jsp" />

</head>
<body>

	<jsp:include page="../include/header.jsp" />

	<jsp:include page="../include/nav.jsp" />
	
	<section>
	
		<div class="section_wrap">
			
			<h3>THIS PAGE IS MY DIARIES.</h3>
			
			<%@page import="com.office.diary.DiaryDto"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />

<link href="./res/css/member/signup_form.css" rel="stylesheet" type="text/css">

<jsp:include page="../include/js/diary.jsp" />

</head>
<body>

	<jsp:include page="../include/header.jsp" />

	<jsp:include page="../include/nav.jsp" />
	
	<section>
	
		<div class="section_wrap">
			
			<h3>CHOOSE DELETE DIARIES.</h3>
			
				<table border="1">
    				<thead>
        				<tr>
            				<th>diaryNO</th>
            				<th>diaryWord</th>
            				<th>delete</th>
        				</tr>
    				</thead>

    				<tbody>
        				<c:forEach var="diary" items="${myDiaries}">
           					 <tr>
            		    		<td>${diary.diaryNo}</td>
                				<td>${diary.diaryWord}</td>
                				<td>
                    				<form action="<%= request.getContextPath() %>/delete_confirm.diary"
                    					  name="delete_form" 
                    					  method="post">
                    					  
                    					<input class="basic_button" type="button" value="DELETE" onclick="deleteForm();">
										<input class="basic_button" type="reset" value="RESET">
                    				</form>
                				</td>
            				</tr>
        				</c:forEach>
    				</tbody>
				</table>
			
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>
			
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>