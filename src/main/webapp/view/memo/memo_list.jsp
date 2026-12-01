
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">

    <jsp:include page="../include/title.jsp" />
    <jsp:include page="../include/js/memo.jsp" />

    <link href="${pageContext.request.contextPath}/res/css/memo/memo.css"
          rel="stylesheet" type="text/css">

</head>
<body>

    <jsp:include page="../include/header.jsp" />

    <jsp:include page="../include/nav.jsp" />

    <section>
        <div class="section_wrap">

            <h1>메모 목록</h1>

            <c:choose>

                <c:when test="${empty memoDtos}">
                    <p>작성한 메모가 없습니다.</p>
                </c:when>

                <c:otherwise>
                    <ul class="memo_list">
                        <c:forEach items="${memoDtos}" var="memoDto">

                        <li>
                            <button type="button"
                                    class="memo_title"
                                    data-memo-no="${memoDto.memoNo}"
                                    onclick="openMemo(this)">

                            <c:out value="${memoDto.memoTitle}" />

                            </button>

							<div class="memo_hidden" hidden><c:out value="${memoDto.memoContent}" /></div>
                            
                        </li>

                        </c:forEach>

                    </ul>

                </c:otherwise>
            </c:choose>


		<dialog id="memoModal">
		
		    <%-- 메모 제목 --%>
		    <h2 id="modalTitle"></h2>
		
		    <%-- 메모 본문 --%>
		    <div id="modalContent"></div>
		
		    <%-- 메모 삭제 요청을 서버에 전달할 form --%>
		    <form action="${pageContext.request.contextPath}/memo_delete.memo"
		          method="POST"
		          onsubmit="return confirm('정말 삭제하시겠습니까?');">
		
		        <%-- 선택한 메모 번호를 저장하는 숨겨진 입력란 --%>
		        <input type="hidden"
		               name="memoNo"
		               id="deleteMemoNo">
		
		        <%-- form 제출 버튼 --%>
		        <button type="submit" class="basic_button">
		
		            삭제
		
		        </button>
		
		        <%-- 팝업 닫기 버튼 --%>
		        <button type="button"
		                class="basic_button"
		                onclick="closeMemo()">
		
		            닫기
		
		        </button>
		
		    </form>
		
		</dialog>

            <a class="memo_write_link"
               href="${pageContext.request.contextPath}/memo_write_form.memo">
                메모 쓰기
            </a>

        </div>
    </section>

    <jsp:include page="../include/footer.jsp" />

</body>
</html>
