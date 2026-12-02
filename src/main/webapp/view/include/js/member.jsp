<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<script>
	const signupForm = () => {
		console.log("signupForm() CALLED!!");
		
		let form = document.signup_form;
		if (form.memId.value === '') {
			alert('Input new member ID!!');
			form.memId.focus();
			
		} else if (form.memPw.value === '') {
			alert('Input new member PW!!');
			form.memPw.focus();
			
		} else if (form.memPw_again.value === '') {
			alert('Again Input new member PW!!');
			form.memPw_again.focus();
			
		} else if (form.memPw.value !== form.memPw_again.value) {
			alert('Check memPw password!!');
			form.memPw.value = '';
			form.memPw_again.value = '';
			form.memPw.focus();
			
		} else if (form.memMail.value === '') {
			alert('Input new member MAIL!!');
			form.memMail.focus();
			
		} else if (form.memPhone.value === '') {
			alert('Input new member PHONE!!');
			form.memPhone.focus();
			
		} else {
			form.submit();
			
		}
		
	} 
	
	
	const signinForm = () => {
		console.log("signinForm() CALLED!!");
		
		let form = document.signin_form;
		if (form.memId.value === '') {
			alert('Input member ID!!');
			form.memId.focus();
			
		} else if (form.memPw.value === '') {
			alert('Input member PW!!');
			form.memPw.focus();
			
		} else {
			form.submit();
			
		}
		
	} 
	
	const modifyForm = () => {
		console.log("modifyForm() CALLED!!");
		
		let form = document.modify_form;
		alert('Change only the data you want to modify');
		if (form.memPw.value !== '' || form.memMail.value !== '' || form.memPhone.value !== '') {
			form.submit();
			
		} else {
			alert('Please Change data!!');
			
		}
	}
	
	const deleteForm = () => {
		
		console.log("deleteForm() CALLED!!");

	    let form = document.delete_form;

	    if (confirm('want Delete?')) {
	        form.submit();
	    }
	    
	}
	
</script>