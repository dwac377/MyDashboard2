
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>RESERVATION MODIFY</title>

<jsp:include page="../include/title.jsp" />

<link href="./res/css/reservation/reservation.css" rel="stylesheet">

</head>
<body>

<jsp:include page="../include/header.jsp" />
<jsp:include page="../include/nav.jsp" />

<section class="reservation_section">

    <div class="reservation_container">

        <div class="reservation_header">
            <h1>RESERVATION MODIFY</h1>
            <p>예약 정보를 수정해 주세요.</p>
        </div>

        <c:choose>

            <c:when test="${reservationResult > 0}">

                <form action="${pageContext.request.contextPath}/hairsalon_reservation_modify_confirm.res"
                      method="post"
                      name="reservation_form">

                    <input type="hidden" name="resNo"
                           value="${reservationDto.resNo}">

                    <div class="reservation_input_area">

                        <div class="reservation_input_group">
                            <label>미용실</label>

                            <select name="hairSalonName"
                                    class="reservation_select">

                                <option value="A미용실"
                                    ${reservationDto.hairSalonName == 'A미용실' ? 'selected' : ''}>
                                    A미용실
                                </option>

                                <option value="B미용실"
                                    ${reservationDto.hairSalonName == 'B미용실' ? 'selected' : ''}>
                                    B미용실
                                </option>

                                <option value="C미용실"
                                    ${reservationDto.hairSalonName == 'C미용실' ? 'selected' : ''}>
                                    C미용실
                                </option>

                            </select>
                        </div>

                        <div class="reservation_input_group">
                            <label>예약 스타일</label>

                            <select name="heirType"
                                    class="reservation_select">

                                <option value="컷트"
                                    ${reservationDto.heirType == '컷트' ? 'selected' : ''}>
                                    컷트
                                </option>

                                <option value="펌"
                                    ${reservationDto.heirType == '펌' ? 'selected' : ''}>
                                    펌
                                </option>

                                <option value="염색"
                                    ${reservationDto.heirType == '염색' ? 'selected' : ''}>
                                    염색
                                </option>

                            </select>
                        </div>

                        <div class="reservation_input_group">
                            <label>예약 시간</label>

                            <input type="text"
                                   name="resTime"
                                   class="reservation_input"
                                   value="${reservationDto.resTime}">
                        </div>

                    </div>

                    <div class="reservation_button_area">

                        <button type="submit"
                                class="reservation_button reservation_submit">
                            수정 완료
                        </button>

                        <a href="${pageContext.request.contextPath}/hairsalon_reservation_view.res"
                           class="reservation_button reservation_reset">
                            돌아가기
                        </a>

                    </div>

                </form>

            </c:when>

            <c:otherwise>

                <p>수정할 예약 정보가 없습니다.</p>

            </c:otherwise>

        </c:choose>

    </div>

</section>

<jsp:include page="../include/footer.jsp" />

</body>
</html>
