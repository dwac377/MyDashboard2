<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
    
	const memoWriteForm = () => {
		console.log("signupForm() CALLED!!");
		
		let form = document.memo_write_form;

		if (form.memoTitle.value === '') {
			alert('Input memoTitle!!');
			form.memoTitle.focus();
			
		} else if (form.memoContent.value === '') {
			alert('Input memoContent!');
			form.memoContent.focus();
		} else {
			form.submit();
		}
	}


	// 메모 조회 팝업 열기
	const openMemo = (button) => {

	    // 클릭한 버튼을 감싸고 있는 li 참조
	    const memo = button.closest("li");

	    // 제목, 본문, 메모 번호 추출
	    const title = button.textContent.trim();
	    const content = memo.querySelector(".memo_hidden").textContent;
	    const memoNo = button.dataset.memoNo;

	    // 조회 영역에 제목과 본문 출력
	    document.getElementById("modalTitle").textContent = title;
	    document.getElementById("modalContent").textContent = content;

	    // 삭제 form에 메모 번호 저장
	    document.getElementById("deleteMemoNo").value = memoNo;

	    // 수정 form에도 메모 번호 저장
	    document.getElementById("modifyMemoNo").value = memoNo;

	    // 조회 영역 출력, 수정 영역 숨기기
	    document.getElementById("memoView").hidden = false;
	    document.getElementById("memoEdit").hidden = true;

	    // 팝업 열기
	    document.getElementById("memoModal").showModal();
	};


	// 메모 수정 화면으로 전환
	const openModify = () => {

	    // 기존 메모 제목과 본문 추출
	    const title = document.getElementById("modalTitle").textContent;
	    const content = document.getElementById("modalContent").textContent;

	    // 기존 데이터를 수정 입력란에 대입
	    document.getElementById("modifyMemoTitle").value = title;
	    document.getElementById("modifyMemoContent").value = content;

	    // 조회 영역 숨기기
	    document.getElementById("memoView").hidden = true;

	    // 수정 영역 출력
	    document.getElementById("memoEdit").hidden = false;
	};


	// 메모 수정 취소
	const cancelModify = () => {

	    // 수정 영역 숨기기
	    document.getElementById("memoEdit").hidden = true;

	    // 기존 조회 영역 출력
	    document.getElementById("memoView").hidden = false;
	};


	// 메모 팝업 닫기
	const closeMemo = () => {

	    document.getElementById("memoModal").close();
	};
		 

    </script>