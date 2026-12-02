
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>HAIR SALON RESERVATION</title>

    <link href="./res/css/reservation/reservation.css" rel="stylesheet">

    <jsp:include page="../include/title.jsp" />
    <jsp:include page="../include/js/reservation.jsp" />
</head>

<body>

    <jsp:include page="../include/header.jsp" />
    <jsp:include page="../include/nav.jsp" />

    <section class="reservation_section">

        <div class="reservation_container">

            <div class="reservation_header">
                <h1>HAIR SALON RESERVATION</h1>
                <p>원하시는 미용실과 스타일을 선택해 주세요.</p>
            </div>

            <form action="<%= request.getContextPath() %>/hairsalon_reservation_confirm.res"
                method="post"
                name="reservation_form"
                class="reservation_form">

                <div class="reservation_input_area">

                    <div class="reservation_input_group">
                        <label for="hairSalonName">미용실 선택</label>

                        <select id="hairSalonName"
                            name="hairSalonName"
                            class="reservation_select"
                            required>

                            <option value="">미용실을 선택하세요</option>
                            <option value="A미용실">A미용실</option>
                            <option value="B미용실">B미용실</option>
                            <option value="C미용실">C미용실</option>

                        </select>
                    </div>

                    <div class="reservation_input_group">
                        <label for="heirType">예약 스타일</label>

                        <select id="heirType"
                            name="heirType"
                            class="reservation_select"
                            required>

                            <option value="">예약하실 스타일을 선택하세요</option>
                            <option value="컷트">컷트</option>
                            <option value="펌">펌</option>
                            <option value="염색">염색</option>

                        </select>
                    </div>

                    <div class="reservation_input_group">
                        <label for="resTime">예약 시간</label>

                        <input type="text"
                            id="resTime"
                            name="resTime"
                            class="reservation_input"
                            placeholder="예: 2026-12-05 14:00"
                            required>
                    </div>

                </div>

                <div class="reservation_button_area">

                    <input type="button"
                        class="reservation_button reservation_submit"
                        value="RESERVATION"
                        onclick="reservationForm();">

                    <input type="reset"
                        class="reservation_button reservation_reset"
                        value="RESET">

                </div>

            </form>

        </div>

    </section>

    <jsp:include page="../include/footer.jsp" />

</body>
</html>
