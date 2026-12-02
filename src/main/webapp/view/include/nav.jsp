<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<link href="./res/css/include/nav.css" rel="stylesheet" type="text/css">
<nav>
	<div class="nav_wrap">
		<a href="<%= request.getContextPath() %>/">홈</a>
		
		<c:choose>
			
			<c:when test="${empty sessionScope.signinedMemId}">
				<a href="${pageContext.request.contextPath}/signup_form.mem">회원가입</a>
				<a href="${pageContext.request.contextPath}/signin_form.mem">로그인</a>
			</c:when>
			
			<c:otherwise>
				<ul>
					<li><a>My data</a>
						<ul>
							<li>
								<a href="${pageContext.request.contextPath}/signout_confirm.mem">로그아웃</a>
							</li>
							<li>
								<a href="${pageContext.request.contextPath}/modify.mem">회원정보 수정</a>
							</li>
							<li>
								<a href="${pageContext.request.contextPath}/delete_form.mem">회원 탈퇴</a>
							</li>
							<li>
								<br>
							</li>
						</ul>	
					</li>
							
					<li><a>To do list</a>
						<ul>
							<li>
								<a href="${pageContext.request.contextPath}/todolist_Write_form.lis">todo-list등록</a>
							</li>
							<li>
								<a href="${pageContext.request.contextPath}/list_view.lis">todo-list보기</a>
							</li>
							<li>
								<br>
							</li>
						</ul> 
					</li>
					
					<li><a>MeMo</a>
						<ul>
							<li>
								<a href="${pageContext.request.contextPath}/memo_write_form.memo">메모 쓰기</a>
							</li>
							<li>
								<br>
							</li>
						</ul>
					</li>		
							
					<li><a>Diary</a>
						<ul>
							<li>
								<a href="${pageContext.request.contextPath}/write_form.diary">다이어리 쓰기</a>
							</li>
							<li>
								<a href="${pageContext.request.contextPath}/list.diary">다이어리 목록</a>
							</li>
							<li>
								<a href="${pageContext.request.contextPath}/delete.diary">다이어리 삭제</a>
							</li>
							<li>
								<br>
							</li>
						</ul>
					</li>
					<li><a>hairsalon reservation</a>
						<ul>
							<li>
								<a href="${pageContext.request.contextPath}/hairsalon_reservation_form.res">미용실 예약하기</a>
							</li>
							<li>
								<a href="${pageContext.request.contextPath}/hairsalon_reservation_confirm.res">미용실 예약 확인</a>
							</li>
							<li>
								<br>
							</li>
						</ul>
					</li>				
							
					
					
				</ul>
			</c:otherwise>
			
		</c:choose>
		
	</div>
</nav>