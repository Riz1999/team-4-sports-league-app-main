
function fetchMessages() {
    fetch('/contact-us/api/messages')
        .then(response => {
            if (!response.ok) {
                throw new Error('Failed to fetch messages');
            }
            return response.json();
        })
        .then(messages => {
            const tbody = document.getElementById('message-list');
            tbody.innerHTML = ''; // Clear existing rows

            messages.forEach(message => {
                const row = document.createElement('tr');
                const rowClass = message.status === "Resolved" ? "resolved-message" : ""; // Add class if resolved

                row.className = rowClass;
                row.innerHTML = `
                    <td>${message.name}</td>
                    <td>${message.email}</td>
                    <td>${message.tel_number}</td>
                    <td>${new Date(message.createdAt).toLocaleString()}</td>
                    <td class="contactusBtn">
                        <button class="showDeleteModalBtn" onclick="showDeleteModal(${message.id})">Delete</button>
                        ${
                    message.status === "Resolved"
                        ? `<button class="unresolve-button" onclick="unresolveMessage(${message.id})">Unresolve</button>`
                        : `<button class="resolve-button" onclick="resolveMessage(${message.id})">Mark as Resolved</button>`

                }
                    </td>
                `;
                tbody.appendChild(row);
            });
        })
        .catch(error => {
            console.error('Error fetching messages:', error);
        });
}

let messageIdToDelete = null;

function showDeleteModal(id) {
    messageIdToDelete = id;
    const deleteModal = document.getElementById("deleteConfirmationModal");
    deleteModal.style.display = "block";
}

function closeDeleteModal() {
    const deleteModal = document.getElementById("deleteConfirmationModal");
    deleteModal.style.display = "none";
    messageIdToDelete = null;
}

function confirmDeleteMessage() {
    if (!messageIdToDelete) return;

    fetch(`/contact-us/api/delete/${messageIdToDelete}`, { method: 'DELETE' })
        .then(response => {
            if (!response.ok) {
                throw new Error('Failed to delete message');
            }
            return response.text();
        })
        .then(message => {
            // alert(message);
            fetchMessages();
        })
        .catch(error => {
            console.error('Error deleting message:', error);
        })
        .finally(() => {
            closeDeleteModal();
        });
}


function resolveMessage(id) {
    fetch(`/contact-us/api/resolve/${id}`, { method: 'POST' })
        .then(response => {
            if (!response.ok) {
                throw new Error('Failed to resolve message');
            }
            return response.text();
        })
        .then(message => {
            // alert(message);
            fetchMessages();
        })
        .catch(error => {
            console.error('Error resolving message:', error);
        });
}
function unresolveMessage(id) {
    fetch(`/contact-us/api/unresolve/${id}`, { method: 'POST' })
        .then(response => {
            if (!response.ok) {
                throw new Error('Failed to unresolve message');
            }
            return response.text();
        })
        .then(message => {
            // alert(message);
            fetchMessages();
        })
        .catch(error => {
            console.error('Error unresolving message:', error);
        });
}


document.addEventListener('DOMContentLoaded', fetchMessages);

fetch('/contact-us/api/about')
    .then(response => response.json())
    .then(data => {
        const aboutUsSection = document.getElementById('about-us-info');
        aboutUsSection.innerHTML = `
                   <h2>About Us</h2>
                   <p>Welcome to <strong>${data.companyName}</strong>, a trusted provider of financial insights and solutions.</p>
                   <p><strong>Address:</strong> ${data.address}</p>
                   <p><strong>Email:</strong> ${data.email}</p>
                   <p><strong>Phone:</strong> ${data.phone}</p>
               `;
    });


document.addEventListener("DOMContentLoaded", function () {

    const confirmationModal = document.getElementById("contactConfirmationModal");
    const envelope = document.getElementById("envelope");
    if (confirmationModal) confirmationModal.style.display = "none";
    if (envelope) envelope.style.display = "none";
    const maxLengths = {
        name: 20,
        email: 50,
        tel_number: 20
    };


    const inputs = {
        name: document.getElementById("name"),
        email: document.getElementById("email"),
        tel_number: document.getElementById("tel_number")
    };

    const counters = {
        name: document.getElementById("nameCounter"),
        email: document.getElementById("emailCounter"),
        tel_number: document.getElementById("telNumberCounter")
    };


    const handleInput = (input, counter, maxLength) => {
        if (input.value.length >= maxLength) {
            input.value = input.value.substring(0, maxLength); // Trim excess characters
        }
        counter.textContent = `${input.value.length} / ${maxLength} characters`; // Update counter
    };
    for (const [key, input] of Object.entries(inputs)) {
        input.addEventListener("input", () => handleInput(input, counters[key], maxLengths[key]));
    }
});


function showConfirmationModal() {
    const confirmationModal = document.getElementById("contactConfirmationModal");
    confirmationModal.style.display = "block";
}

function closeConfirmationModals() {
    const confirmationModal = document.getElementById("contactConfirmationModal");
    confirmationModal.style.display = "none";
}


function submitContactForm() {
    closeConfirmationModals();

    const formData = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        tel_number: document.getElementById("tel_number").value,
    };

    fetch('/contact-us/api/submit', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData),
    })
        .then(response => response.text())
        .then(message => {
            document.getElementById("contact-form").reset();
            const popupText = `Thank you, ${formData.name}! Your message has been sent.`;
            showPopupMessage(popupText); // Reuse the popup for a success message.
        })
        .catch(error => console.error('Error:', error));
}



function showEnvelopeAnimation() {
    const envelope = document.getElementById("envelope");
    envelope.style.display = "block";
    playSound();
    setTimeout(() => {
        envelope.style.display = "none";
    }, 3000);
}
function playSound() {
    const audio = new Audio('/sounds/woosh.mp3');
    audio.play();
}
function showPopupMessage(message) {
    const popup = document.getElementById("popupMessage");
    const popupText = document.getElementById("popupText");

    popupText.textContent = message; // Set the error message
    popup.classList.remove("hidden"); // Show the pop-up
}

function closePopup() {
    const popup = document.getElementById("popupMessage");
    popup.classList.add("hidden"); // Hide the pop-up
}

function validateAndSubmitContactForm() {
    const name = document.getElementById("name").value.trim();
    const email = document.getElementById("email").value.trim();
    const telNumber = document.getElementById("tel_number").value.trim();

    if (!name || !email || !telNumber) {
        showPopupMessage("Please fill out all the fields before sending the message.");
        return;
    }

    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailRegex.test(email)) {
        showPopupMessage("Please enter a valid email address.");
        return;
    }

    const phoneRegex = /^[\d+]+$/;
    if (!phoneRegex.test(telNumber)) {
        showPopupMessage("Please enter a valid telephone number (numbers and '+' only).");
        return;
    }

    showConfirmationModal();
}


