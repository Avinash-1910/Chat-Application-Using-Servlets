function sendMessage() {

    let input = document.getElementById("msg");

    let msg = input.value.trim();

    if (msg === "") {
        return;
    }

    fetch("MessageServlet", {
        method: "POST",
        headers: {
            "Content-Type":
                "application/x-www-form-urlencoded"
        },
        body: "message=" + msg
    });

    input.value = "";
}

function loadMessages() {

    fetch("MessageServlet")
        .then(res => res.text())
        .then(data => {

            document.getElementById("chatBox")
                .innerText = data;

        });
}

document.addEventListener(
    "DOMContentLoaded",
    function () {

        document.getElementById("msg")
            .addEventListener(
                "keypress",
                function (e) {

                    if (e.key === "Enter") {
                        sendMessage();
                    }
                });
    });