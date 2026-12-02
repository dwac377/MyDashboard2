
<script>
    const writeForm = () => {
        console.log("");

        let form = document.write_form;
        if (form.listWord.value === '') {
            alert("Pleas input to-do list")

            form.diaryWord.focus();
        } else {
            form.submit();
        }
    }
    
    const modifyForm = () => {

        console.log("");

        let form = document.modify_form;
        let listWord = form.listWord.value.trim();

        if (listWord === '') {

            alert("Please input to-do list");
            form.listWord.focus();

        }

        else if (listWord.length > 100) {

            alert("To-do list must be 100 characters or less");
            form.listWord.focus();

        }

        else {

            form.listWord.value = listWord;
            form.submit();

        }

    }
    
    //ai도움
    document.addEventListener("DOMContentLoaded", () => {

        const checkBoxes = document.querySelectorAll(".todo-checkbox");

        checkBoxes.forEach((checkBox) => {

            checkBox.addEventListener("change", () => {

                const listNo = checkBox.dataset.listNo;
                const checked = checkBox.checked;

                const xhr = new XMLHttpRequest();

                xhr.open("POST", "<%= request.getContextPath() %>/todolist_checkbox_update.lis", true);

                xhr.setRequestHeader(
                    "Content-Type",
                    "application/x-www-form-urlencoded"
                );

                xhr.send(
                    "listNo=" + encodeURIComponent(listNo) +
                    "&checkBox=" + encodeURIComponent(checked)
                );

            });

        });

    });

</script>