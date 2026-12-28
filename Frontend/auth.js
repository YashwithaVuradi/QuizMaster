
// Check whether a student is logged in
const studentEmail = localStorage.getItem("studentEmail");

if (!studentEmail) {
    alert("Please login first!");
    window.location.replace("login.html");
}

