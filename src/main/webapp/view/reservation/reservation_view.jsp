
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>RESERVATION VIEW</title>

<jsp:include page="../include/title.jsp" />

<link href="./res/css/reservation/reservation.css" rel="stylesheet">

</head>

<body>

    
    <jsp:include page="../include/header.jsp" />

    
    <jsp:include page="../include/nav.jsp" />


    <section class="reservation_section">

        <div class="reservation_container reservation_result_container">

            <c:choose>

                <%-- 예약 정보가 있는 경우 --%>
                <c:when test="${reservationResult > 0}">

                    <div class="reservation_result_header">

                        <h1>RESERVATION COMPLETE</h1>

                        <p>예약 정보를 확인해 주세요.</p>

                    </div>


                    <div class="reservation_result_info">

                        <h2>예약 정보</h2>


                        <div class="reservation_info_item">

                            <span class="reservation_info_label">
                                미용실
                            </span>

                            <span class="reservation_info_value">
                                <c:out value="${reservationDto.hairSalonName}" />
                            </span>

                        </div>


                        <div class="reservation_info_item">

                            <span class="reservation_info_label">
                                예약 스타일
                            </span>

                            <span class="reservation_info_value">
                                <c:out value="${reservationDto.heirType}" />
                            </span>

                        </div>


                        <div class="reservation_info_item">

                            <span class="reservation_info_label">
                                예약 시간
                            </span>

                            <span class="reservation_info_value">
                                <c:out value="${reservationDto.resTime}" />
                            </span>

                        </div>

                    </div>


                    <p class="reservation_result_message">
                        저희 미용실을 이용해 주셔서 감사합니다.
                    </p>


                    <!-- 예약 수정 / 취소 버튼 -->
                    <div class="reservation_button_area">


                        <%-- 예약 수정 --%>
                        <a href="${pageContext.request.contextPath}/hairsalon_reservation_modify_form.res"
                           class="reservation_button reservation_submit">

                            예약 수정

                        </a>


                        <%-- 예약 취소 --%>
                        <form action="${pageContext.request.contextPath}/hairsalon_reservation_delete_confirm.res"
                              method="post"
                              onsubmit="return confirm('예약을 취소하시겠습니까?');">

                            <input type="hidden"
                                   name="resNo"
                                   value="${reservationDto.resNo}">

                            <button type="submit"
                                    class="reservation_button reservation_cancel">

                                예약 취소

                            </button>

                        </form>


                    </div>

                </c:when>


                <%-- 예약 정보가 없는 경우 --%>
                <c:otherwise>

                    <div class="reservation_result_header">

                        <h1>RESERVATION NOT FOUND</h1>

                        <p>등록된 예약 정보가 없습니다.</p>

                    </div>


                    <p class="reservation_result_message">
                        예약 내역이 없습니다.
                    </p>

                </c:otherwise>

            </c:choose>

        </div>

    </section>


    
    <jsp:include page="../include/footer.jsp" />


</body>
</html>

