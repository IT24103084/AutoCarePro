document.addEventListener("DOMContentLoaded", () => {
    // ✅ Get logged in user from localStorage (saved by login.js)
    const loggedInUser = localStorage.getItem("loggedInUser");

    if (!loggedInUser) {
        window.location.href = "../index/login.html";
        return;
    }

    const user = JSON.parse(loggedInUser);

    // ✅ Check role — redirect if not a regular user
    if (!user || (user.role !== "USER" && user.role !== "User")) {
        window.location.href = "../index/login.html";
        return;
    }

    // Handle logout button
    const logoutBtn = document.getElementById("logoutBtn");
    if (logoutBtn) {
        logoutBtn.addEventListener("click", () => {
            localStorage.clear();
            window.location.href = "../index/login.html";
        });
    }
});