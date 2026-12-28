
let questionId;
let selectedAnswer = "";

async function loadQuiz() {
    try {
        const response = await fetch("http://localhost:8081/questions/all");
        const questions = await response.json();

        if (questions.length === 0) {
            document.getElementById("question").textContent = "No questions available.";
            return;
        }

        const q = questions[0];
        questionId = q.id;

       document.getElementById("question").textContent = q.question;

        const optionsDiv = document.getElementById("options");

        optionsDiv.innerHTML = `
            <button onclick="selectAnswer('A')">A. ${q.optionA}</button><br><br>
            <button onclick="selectAnswer('B')">B. ${q.optionB}</button><br><br>
            <button onclick="selectAnswer('C')">C. ${q.optionC}</button><br><br>
            <button onclick="selectAnswer('D')">D. ${q.optionD}</button>
        `;

    } catch (error) {
        document.getElementById("question").textContent =
            "Cannot load quiz. Check your backend.";
    }
}

function selectAnswer(answer) {
    selectedAnswer = answer;
    document.getElementById("message").textContent =
        "Selected answer: " + answer;
}

async function submitQuiz() {
    if (selectedAnswer === "") {
        alert("Please select an answer!");
        return;
    }

    const email = "yashwitha@example.com";

    try {
        const response = await fetch("http://localhost:8081/results/submit", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                studentEmail: email,
                answers: {
                    [questionId]: selectedAnswer
                }
            })
        });

        const result = await response.json();

        if (!response.ok) {
            console.error("Backend error:", result);
            alert("Submission failed. Check the browser console.");
            return;
        }

        localStorage.setItem("quizResult", JSON.stringify(result));
        window.location.href = "result.html";

    } catch (error) {
        console.error("Submit error:", error);
        alert("Could not submit quiz. Check the browser console.");
    }
}


loadQuiz();
