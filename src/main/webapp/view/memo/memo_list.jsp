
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

    <%-- 기존 메모 조회 영역 --%>
    <div id="memoView">

        <h2 id="modalTitle"></h2>

        <div id="modalContent"></div>

        <%-- 기존 삭제 form --%>
        <form action="${pageContext.request.contextPath}/memo_delete.memo"
              method="POST"
              onsubmit="return confirm('정말 삭제하시겠습니까?');">

            <input type="hidden"
                   name="memoNo"
                   id="deleteMemoNo">

            <%-- 수정 화면으로 전환 --%>
            <button type="button"
                    class="basic_button"
                    onclick="openModify()">

                수정

            </button>

            <button type="submit" class="basic_button">

                삭제

            </button>

            <button type="button"
                    class="basic_button"
                    onclick="closeMemo()">

                닫기

            </button>

        </form>

    </div>


    <%-- 메모 수정 영역: 평소에는 숨겨 둠 --%>
    <div id="memoEdit" hidden>

        <h2>메모 수정</h2>

        <%-- 수정된 데이터를 서버에 전달하는 form --%>
        <form action="${pageContext.request.contextPath}/memo_modify.memo"
              method="POST"
              id="memoModifyForm">

            <%-- 수정 대상 메모 번호 --%>
            <input type="hidden"
                   name="memoNo"
                   id="modifyMemoNo">

            <%-- 수정할 제목 --%>
            <input type="text"
                   class="basic_input"
                   name="memoTitle"
                   id="modifyMemoTitle"
                   required>

            <%-- 수정할 본문 --%>
            <textarea class="basic_input"
                      name="memoContent"
                      id="modifyMemoContent"
                      required></textarea>

            <%-- 수정 요청 전송 --%>
            <button type="submit" class="basic_button">

                수정 완료

            </button>

            <%-- 기존 조회 화면으로 복귀 --%>
            <button type="button"
                    class="basic_button"
                    onclick="cancelModify()">

                취소

            </button>

        </form>

    </div>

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
