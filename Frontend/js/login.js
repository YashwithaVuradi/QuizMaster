
document.getElementById("loginForm").addEventListener("submit", async function (event) {
    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const message = document.getElementById("message");

    try {
        const response = await fetch("http://localhost:8081/students/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: email,
                password: password
            })
        });

        const data = await response.json();

        if (response.ok) {

            // Save logged-in student's email
            localStorage.setItem("studentEmail", email);

            message.textContent = "Login successful!";
            message.style.color = "green";

            window.location.href = "student-dashboard.html";

        } else {
            message.textContent = data.message || "Invalid email or password";
            message.style.color = "red";
        }

    } catch (error) {
        message.textContent = "Cannot connect to backend. Make sure Spring Boot is running.";
        message.style.color = "red";
    }
});
