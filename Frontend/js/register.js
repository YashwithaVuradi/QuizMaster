
document.getElementById("registerForm").addEventListener("submit", async function (event) {
    event.preventDefault();

    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const message = document.getElementById("message");

    try {
        const response = await fetch("http://localhost:8081/students/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                name: name,
                email: email,
                password: password
            })
        });

        const data = await response.json();

        if (response.ok) {
            message.textContent = "Registration successful! Please login.";
            message.style.color = "green";
        } else {
            message.textContent = data.message || "Registration failed.";
            message.style.color = "red";
        }
    } catch (error) {
        message.textContent = "Cannot connect to backend.";
        message.style.color = "red";
    }
});
