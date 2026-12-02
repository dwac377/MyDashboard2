<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<jsp:include page="../include/title.jsp" />

<link href="${pageContext.request.contextPath}/res/css/memo/memo.css" rel="stylesheet" type="text/css">

<jsp:include page="../include/js/memo.jsp" />
    
</head>
<body>

	<jsp:include page="../include/header.jsp" />
	
	<jsp:include page="../include/nav.jsp" />
	
	<section>
		<div class="section_wrap">
			
			<h1>이것은 메모장</h1>
			<br>
			<form 
				action="<%= request.getContextPath() %>/memo_write_confirm.memo" 
				method="POST" 
				name="memo_write_form">
				
				<input class="basic_input" type="text" name="memoTitle" placeholder="메모 제목 20자 이하만...">
				<br> 
				<textarea class="basic_input"
                    name="memoContent"
                    placeholder="메모장 500자 이하만...">
                </textarea>

				<br><br>
				<input class="basic_button" type="button" value="메모 업로드" onclick="memoWriteForm();">
				&nbsp; &nbsp;
				<input class="basic_button" type="reset" value="내용 지우기">
			</form>	
			
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>