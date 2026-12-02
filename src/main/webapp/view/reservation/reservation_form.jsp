
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <jsp:include page="../include/title.jsp" />
    <link href="./res/css/reservationt/reservation.css" rel="stylesheet">
    <jsp:include page="../include/js/reservation.jsp" />
</head>
<body>
    <jsp:include page="../include/header.jsp" />
    <jsp:include page="../include/nav.jsp" />

			<section>
			<div class="section_wrap">
			
				<h1>HAIR SALON RESERVATION</h1>
				
				<form action="<%= request.getContextPath() %>/hairsalon_reservation_confirm.res" 
					method="post" 
					name="reservation_form">
					
					<select class="basic_select" name="hairSalonName">
						<option value="">미용실을 선택하세요</option>
						<option value="A미용실">A미용실</option>
						<option value="B미용실">B미용실</option>
						<option value="C미용실">C미용실</option>
					</select>
					<br>
					<select class="basic_select" name="heirType">
						<option value="">예약하실 스타일을 선택하세요</option>
						<option value="컷트">컷트</option>
						<option value="펌">펌</option>
						<option value="염색">염색</option>
					</select>
					<br>
					<input class="basic_input" type="text" name="resTime" placeholder="예약 시간을 입력하세요">					
					<br>
					<input class="basic_button" type="button" value="RESERVATION" onclick="reservationForm();">
					<input class="basic_button" type="reset" value="RESET">
					
				</form>
				
			</div>
		</section>

    <jsp:include page="../include/footer.jsp" />
</body>
</html>