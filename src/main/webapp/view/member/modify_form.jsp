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
				
				<%-- pk값 
				<input type="hidden" name="fvp_no" value="${selectedVaccinDto.fvp_no}"> --%>
			
				<input class="basic_input" type="password" name="memPw" value="${selectedMemberDto.memPw}" placeholder="Input new PW">
				<br>
				<input class="basic_input" type="password" name="memPw_again" value="${selectedMemberDto.memPw}" placeholder="Input new PW Again">
				
				<%-- 더미데이터 활용 시 문법 
				<select class="basic_select" name="ss_number">
					<option value="">-- 선택 --</option>
					<option value="720520-1018547" 
						<c:if test="${selectedVaccinDto.ss_number eq '720520-1018547'}">selected</c:if>>720520-1******</option>
					<option value="710210-2084561" 
						<c:if test="${selectedVaccinDto.ss_number eq '710210-2084561'}">selected</c:if>>710210-2******</option>
					<option value="941230-1075214"
						<c:if test="${selectedVaccinDto.ss_number eq '941230-1075214'}">selected</c:if>>941230-1******</option>
					<option value="650215-2050128" 
						<c:if test="${selectedVaccinDto.ss_number eq '650215-2050128'}">selected</c:if>>650215-2******</option>
					<option value="800710-1025698" 
						<c:if test="${selectedVaccinDto.ss_number eq '800710-1025698'}">selected</c:if>>800710-1******</option>
				</select> --%>
				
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