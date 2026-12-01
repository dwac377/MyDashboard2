<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <%-- 기존 공통 CSS 적용 --%>
    <jsp:include page="../include/title.jsp" />

    <link href="${pageContext.request.contextPath}/res/css/memo/memo.css"
          rel="stylesheet">

</head>
<body>

    <%-- 기존 대시보드 서식 유지 --%>
    <jsp:include page="../include/header.jsp" />
    <jsp:include page="../include/nav.jsp" />

    <section>

        <div class="section_wrap">

            <%-- Controller에서 전달한 메모 본문 출력 --%>
            <div class="memo_content"><c:out value="${memoContent}" /></div>

            <%-- 메모 목록으로 돌아가기 --%>
            <a class="memo_back_button"
               href="${pageContext.request.contextPath}/memo_list.memo">

                목록으로

            </a>

        </div>

    </section>

    <jsp:include page="../include/footer.jsp" />

</body>
</html>