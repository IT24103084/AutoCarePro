document.addEventListener("DOMContentLoaded", () => {
    let users = [];

    const usersTableBody = document.querySelector("#usersTable tbody");
    const userModal = document.getElementById("userModal");
    const modalClose = document.querySelector(".modal .close");
    const userForm = document.getElementById("userForm");
    const messageBox = document.getElementById("message");

    // Fetch users and populate table
    function fetchAndPopulateUsers() {
        usersTableBody.innerHTML = `<tr><td colspan="6" class="text-center">Loading...</td></tr>`;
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
            usersTableBody.innerHTML = `<tr><td colspan="6" class="text-center">No users found</td></tr>`;
            return;
        }
        const fragment = document.createDocumentFragment();
        users.forEach((user, index) => {
            const row = document.createElement("tr");
            // ✅ Show customId if available, otherwise generate display ID
            const displayId = user.customId || `USER-${String(index + 1).padStart(3, '0')}`;
            row.innerHTML = `
                <td>${displayId}</td>
                <td>${user.name || ""}</td>
                <td>${user.email || ""}</td>
                <td>${user.phone || ""}</td>
                <td>${user.role || ""}</td>
                <td>
                    <button class="btn editBtn" data-id="${user.id}"><i class="fas fa-edit"></i></button>
                    <button class="btn deleteBtn" data-id="${user.id}"><i class="fas fa-trash"></i></button>
                </td>
            `;
            fragment.appendChild(row);
        });
        usersTableBody.appendChild(fragment);
    }

    function openModal(user) {
        document.getElementById("userId").value = user.id;
        document.getElementById("userName").value = user.name;
        document.getElementById("userEmail").value = user.email;
        document.getElementById("userPhone").value = user.phone;
        document.getElementById("userPassword").value = "";
        document.getElementById("userIsAdmin").value = user.role;
        document.getElementById("userModalTitle").textContent = "Edit User";
        userModal.style.display = "block";
    }

    function closeModal() {
        userModal.style.display = "none";
        userForm.reset();
    }

    function updateUser(data) {
        const updateData = {
            name: data.name,
            email: data.email,
            phone: data.phone,
            role: data.role
        };
        if (data.password) updateData.password = data.password;

        fetch(`http://localhost:8080/api/users/${data.id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(updateData)
        })
        .then(response => {
            if (!response.ok) throw new Error("Failed to update user");
            showMessage("User updated successfully.");
            fetchAndPopulateUsers();
        })
        .catch(error => {
            console.error("Error:", error);
            showMessage("Failed to update user.", false);
        });
    }

    function deleteUser(id) {
        fetch(`http://localhost:8080/api/users/${id}`, {
            method: "DELETE",
            headers: { "Content-Type": "application/json" }
        })
        .then(response => {
            if (!response.ok) throw new Error("Failed to delete user");
            showMessage("User deleted.");
            fetchAndPopulateUsers();
        })
        .catch(error => {
            console.error("Error:", error);
            showMessage("Failed to delete user.", false);
        });
    }

    // Event listeners
    usersTableBody.addEventListener("click", (e) => {
        if (e.target.closest(".editBtn")) {
            const id = e.target.closest(".editBtn").dataset.id;
            const user = users.find(u => u.id === id);
            if (user) openModal(user);
        }
        if (e.target.closest(".deleteBtn")) {
            const id = e.target.closest(".deleteBtn").dataset.id;
            if (confirm("Are you sure you want to delete this user?")) {
                deleteUser(id);
            }
        }
    });

    userForm.addEventListener("submit", (e) => {
        e.preventDefault();
        const id = document.getElementById("userId").value;
        const name = document.getElementById("userName").value.trim();
        const email = document.getElementById("userEmail").value.trim();
        const phone = document.getElementById("userPhone").value.trim();
        const password = document.getElementById("userPassword").value.trim();
        const role = document.getElementById("userIsAdmin").value.trim();
        updateUser({ id, name, email, phone, password, role });
        closeModal();
    });

    modalClose.addEventListener("click", closeModal);
    window.addEventListener("click", (e) => {
        if (e.target === userModal) closeModal();
    });

    fetchAndPopulateUsers();
});