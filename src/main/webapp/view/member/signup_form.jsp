<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
			
			<h1>SIGNUP FORM</h1>
			<br>
			
			<form 
				action="<%= request.getContextPath() %>/signup_confirm.mem" 
				method="POST" 
				name="signup_form">
				
				<input class="basic_input" type="text" name="memId" placeholder="Input new member ID!!">
				<br> 
				<input class="basic_input" type="password" name="memPw" placeholder="Input new member PW!!">
				<br> 
				<input class="basic_input" type="password"name="memPw_again" placeholder="Input new member PW Again!!">
				<br>
				<input class="basic_input" type="email" name="memMail" placeholder="Input new member MAIL!!">
				<br> 
				<input class="basic_input" type="text" name="memPhone" placeholder="Input new member PHONE!!">
				<br><br>
				<input class="basic_button" type="button" value="SIGN UP" onclick="signupForm();">
				&nbsp; &nbsp;
				<input class="basic_button" type="reset" value="RESET">
			</form>
			
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>