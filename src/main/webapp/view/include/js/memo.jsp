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


	const openMemo = (button) => {

		// 1. 클릭한 버튼을 감싸고 있는 li 태그 참조
		const memo = button.closest("li");

		// 2. 버튼에 출력된 메모 제목 가져오기
		const title = button.textContent.trim();

		// 3. 같은 li 내부에 숨겨진 메모 본문 가져오기
		const content = memo.querySelector(".memo_hidden").textContent;

		// 4. 팝업의 제목 출력
		document.getElementById("modalTitle").textContent = title;

		// 5. 팝업의 본문 출력
		document.getElementById("modalContent").textContent = content;
		
		// 5. 선택한 메모 번호를 삭제
		document.getElementById("deleteMemoNo").value = button.dataset.memoNo;

		// 6. 모달 팝업 출력
		document.getElementById("memoModal").showModal();
	};


// 메모 팝업 닫기
const closeMemo = () => {

    document.getElementById("memoModal").close();
};
		 

    </script>