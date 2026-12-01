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

    </script>