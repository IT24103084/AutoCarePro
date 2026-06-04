document.addEventListener("DOMContentLoaded", () => {
    let users = [];

    const usersTableBody = document.querySelector("#usersTable tbody");
    const messageBox = document.getElementById("message");

    function fetchAndPopulateUsers() {
        usersTableBody.innerHTML = `<tr><td colspan="5" class="text-center">Loading...</td></tr>`;
        fetch("http://localhost:8080/api/users")
            .then(response => {
                if (!response.ok) throw new Error("Network response was not ok");
                return response.json();
            })
            .then(data => {
                users = data;
                populateTable();
            })
            .catch(error => {
                console.error("Error:", error);
                showMessage("Failed to fetch users.", false);
            });
    }

    function showMessage(message, isSuccess = true) {
        messageBox.textContent = message;
        messageBox.style.display = "block";
        messageBox.style.backgroundColor = isSuccess ? "#d4edda" : "#f8d7da";
        messageBox.style.color = isSuccess ? "#155724" : "#721c24";
        messageBox.style.padding = "10px";
        messageBox.style.borderRadius = "5px";
        setTimeout(() => messageBox.style.display = "none", 3000);
    }

    function populateTable() {
        usersTableBody.innerHTML = "";
        if (!users || users.length === 0) {
            usersTableBody.innerHTML = `<tr><td colspan="5" class="text-center">No users found</td></tr>`;
            return;
        }
        const fragment = document.createDocumentFragment();
        users.forEach((user, index) => {
            const row = document.createElement("tr");
            // ✅ Show customId instead of MongoDB ID
            const displayId = user.customId || `USER-${String(index + 1).padStart(3, '0')}`;
            row.innerHTML = `
                <td>${displayId}</td>
                <td>${user.name || ""}</td>
                <td>${user.email || ""}</td>
                <td>${user.phone || ""}</td>
                <td>${user.role || ""}</td>
            `;
            fragment.appendChild(row);
        });
        usersTableBody.appendChild(fragment);
    }

    fetchAndPopulateUsers();
});