
<script>

    const reservationForm = () => {

        console.log("reservationForm()");

        let form = document.reservation_form;

        // 미용실 선택 확인
        if (form.hairSalonName.value === '') {

            alert('미용실을 선택해 주세요.');
            form.hairSalonName.focus();

        }

        // 예약 스타일 선택 확인
        else if (form.heirType.value === '') {

            alert('예약하실 스타일을 선택해 주세요.');
            form.heirType.focus();

        }

        // 예약 시간 입력 확인
        else if (form.resTime.value.trim() === '') {

            alert('예약 시간을 입력해 주세요.');
            form.resTime.focus();

        }

        // 모든 유효성 검사 통과
        else {

            form.submit();

        }

    }

</script>

