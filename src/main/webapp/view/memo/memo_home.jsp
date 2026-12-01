
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">

    <jsp:include page="../include/title.jsp" />

    <link href="${pageContext.request.contextPath}/res/css/memo/memo.css"
          rel="stylesheet">
</head>
<body>

    <jsp:include page="../include/header.jsp" />

    <jsp:include page="../include/nav.jsp" />

    <section>
        <div class="section_wrap">

            <h1>메모장</h1>

            <div class="memo_menu">

                <a class="memo_menu_button"
                   href="${pageContext.request.contextPath}/memo_write_form.memo">
                    메모 작성
                </a>

                <a class="memo_menu_button"
                   href="${pageContext.request.contextPath}/memo_list.memo">
                    메모 목록
                </a>

            </div>

        </div>
    </section>

    <jsp:include page="../include/footer.jsp" />

</body>
</html>
