<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

<link href="${pageContext.request.contextPath}/res/css/index.css" rel="stylesheet" type="text/css">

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
				
				<input class="basic_input" type="text" name="memoTitle" placeholder="Input memoTitle">
				<br> 
				<textarea class="basic_input"
                    name="memoContent"
                    placeholder="Input memoContent">
                </textarea>

				<br><br>
				<input class="basic_button" type="button" value="메모 업로드" onclick="memoWriteForm();">
				&nbsp; &nbsp;
				<input class="basic_button" type="reset" value="RESET">
			</form>
			
		</div>
	</section>
	
	<jsp:include page="../include/footer.jsp" />

</body>
</html>