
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
                                    onclick="openMemo(this)">

                            <c:out value="${memoDto.memoTitle}" />

                            </button>

                            <div class="memo_hidden" hidden>

                                <c:out value="${memoDto.memoContent}" />

                            </div>
                            
                        </li>

                        </c:forEach>

                    </ul>

                </c:otherwise>
            </c:choose>


            <!-- 메모 내용을 출력할 모달 팝업 -->
            <dialog id="memoModal">

                <!-- 클릭한 메모 제목 출력 영역 -->
                <h2 id="modalTitle"></h2>

                <!-- 클릭한 메모 본문 출력 영역 -->
                <div id="modalContent"></div>

                <!-- 팝업 닫기 버튼 -->
                <button type="button"
                        class="basic_button"
                        onclick="closeMemo()">

                    닫기
                </button>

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
