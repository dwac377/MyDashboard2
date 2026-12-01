<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />

<link href="./res/css/member/member.css" rel="stylesheet">

<jsp:include page="../include/js/member.jsp" />

</head>
<body>

	<jsp:include page="../include/header.jsp" />
	
	<jsp:include page="../include/nav.jsp" />
	
	<section>
		<div class="section_wrap">
			
			<h1>MODIFY FORM</h1>
			<br>
			
			<form 
				action="<%= request.getContextPath() %>/modify_confirm.mem"
				method="POST"
				name="modify_form">
				
				<input type="hidden" name="memId" value="${selectedMemberDto.memId}" readonly>
			
				<input class="basic_input" type="password" name="memPw" value="${selectedMemberDto.memPw}" placeholder="Input new PW">
				<br>
				<input class="basic_input" type="password" name="memPw_again" value="${selectedMemberDto.memPw}" placeholder="Input new PW Again">
				<br>
				<input class="basic_input" type="email" name="memMail" value="${selectedMemberDto.memMail}" placeholder="Input new mail">
				<br>
				<input class="basic_input" type="text" name="memPhone" value="${selectedMemberDto.memPhone}" placeholder="Input new phone">
				<br><br>
				<input class="basic_button" type="button" value="MODIFY" onclick="modifyForm();">
				&nbsp; &nbsp;
				<input class="basic_button" type="reset" value="RESET">
			</form>
			
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>