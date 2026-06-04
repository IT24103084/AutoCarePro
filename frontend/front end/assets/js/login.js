document.getElementById("loginForm").addEventListener("submit", async function (e) {
  e.preventDefault();

  const email = document.getElementById("email").value.trim();
  const password = document.getElementById("password").value.trim();
  const messageBox = document.getElementById("loginMessage");

  try {
    const response = await fetch("http://localhost:8080/api/users/login", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email, password }),
    });

    if (response.status === 401) {
      messageBox.style.display = "block";
      messageBox.style.backgroundColor = "#ffe0e0";
      messageBox.style.color = "#c00";
      messageBox.textContent = "Invalid email or password.";
      return;
    }

    if (!response.ok) {
      throw new Error("Server error");
    }

    const user = await response.json();

    // Save user info to localStorage for use across pages
    localStorage.setItem("loggedInUser", JSON.stringify(user));

    // ✅ Redirect based on role
    if (user.role === "ADMIN") {
      window.location.href = "../admin/userManagement.html";
    } else {
      window.location.href = "../user/index.html";
    }

  } catch (error) {
    console.error("Login error:", error);
    messageBox.style.display = "block";
    messageBox.style.backgroundColor = "#ffe0e0";
    messageBox.style.color = "#c00";
    messageBox.textContent = "Failed to connect to server. Make sure the backend is running.";
  }
});