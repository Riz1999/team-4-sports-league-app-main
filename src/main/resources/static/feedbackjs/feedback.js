// Existing DOMContentLoaded event
document.addEventListener("DOMContentLoaded", function () {


    const deleteModal = document.getElementById("feedbackDeleteModal");
    if (deleteModal) {
        deleteModal.style.display = "none";
    }

    const envelope = document.getElementById("envelope");
    if (envelope) {
        envelope.style.display = "none";
    }

    const feedbackConfirmationModal = document.getElementById("feedbackConfirmationModal");
    if (feedbackConfirmationModal) {
        feedbackConfirmationModal.style.display = "none";
    }

    // Input validation with counters
    const nameInput = document.getElementById("name");
    const emailInput = document.getElementById("email");
    const feedbackInput = document.getElementById("feedbackText");

    const nameCounter = document.getElementById("nameCounter");
    const emailCounter = document.getElementById("emailCounter");
    const feedbackCounter = document.getElementById("feedbackCounter");

    const maxLengths = {
        name: 20,
        email: 50,
        feedbackText: 100,
    };

    const handleInput = (input, counter, maxLength) => {
        if (input.value.length >= maxLength) {
            input.value = input.value.substring(0, maxLength); // Trim excess characters
        }
        counter.textContent = `${input.value.length} / ${maxLength} characters`;
    };

    if (nameInput) {
        nameInput.addEventListener("input", () => handleInput(nameInput, nameCounter, maxLengths.name));
    }

    if (emailInput) {
        emailInput.addEventListener("input", () => handleInput(emailInput, emailCounter, maxLengths.email));
    }

    if (feedbackInput) {
        feedbackInput.addEventListener("input", () => handleInput(feedbackInput, feedbackCounter, maxLengths.feedbackText));
    }
});



function submitForm(event, form) {
    event.preventDefault(); // Prevent the default form submission
    const formData = new FormData(form);

    fetch(form.action, {
        method: form.method,
        body: formData,
    })
        .then(response => {
            if (response.ok) {
                console.log("Action successful");
                location.reload(); // Reload the page to reflect changes
            } else {
                console.error("Action failed");
            }
        })
        .catch(error => console.error("Error:", error));
}




// Other existing functions remain unchanged
function showModal() {
    const form = document.getElementById("feedbackForm");
    if (form.checkValidity()) {
        const confirmModal = document.getElementById("confirmModal");
        confirmModal.style.display = "block";
    } else {
        form.reportValidity();
    }
}

function closeModal() {
    const confirmModal = document.getElementById("confirmModal");
    confirmModal.style.display = "none";
}

function submitFormWithAnimation() {
    closeModal();
    showEnvelopeAnimation();
    showFeedbackConfirmation();
    setTimeout(() => {
        const form = document.getElementById("feedbackForm");
        form.submit();
    }, 3000);
}

function playSound() {
    const audio = new Audio('/sounds/woosh.mp3');
    audio.play(); // Play the sound
}

function showEnvelopeAnimation() {
    const envelope = document.getElementById("envelope");
    envelope.style.display = "block";
    playSound();
    setTimeout(() => {
        envelope.style.display = "none";
    }, 3000);
}

function showFeedbackConfirmation() {
    const senderName = document.getElementById("name").value;
    const confirmationMessage = `Thank you, ${senderName}! We have received your feedback.`;

    document.getElementById("confirmationMessage").innerText = confirmationMessage;

    const feedbackConfirmationModal = document.getElementById("feedbackConfirmationModal");
    feedbackConfirmationModal.style.display = "block";
}

function closeConfirmationModal() {
    const feedbackConfirmationModal = document.getElementById("feedbackConfirmationModal");
    feedbackConfirmationModal.style.display = "none";
}

function clearFormOnLoad() {
    const form = document.getElementById("feedbackForm");
    if (form) {
        form.reset();
    }
}

window.onload = clearFormOnLoad;
let formToSubmit = null;



function closeConfirmationModal() {
    const modal = document.getElementById("confirmationModal");
    if (modal) {
        modal.style.display = "none"; // Hide the modal
    }
}

// function confirmDelete() {
//     if (formToSubmit) {
//         formToSubmit.submit(); // Submit the form
//     }
// }


let feedbackFormToSubmit = null;

function showFeedbackDeleteConfirmation(form) {
    feedbackFormToSubmit = form; // Store the form to be submitted
    const confirmationModal = document.getElementById("feedbackDeleteConfirmationModal");
    confirmationModal.style.display = "block"; // Show the modal
}

function closeFeedbackDeleteModal() {
    const confirmationModal = document.getElementById("feedbackDeleteConfirmationModal");
    confirmationModal.style.display = "none"; // Hide the modal
    feedbackFormToSubmit = null; // Reset the form
}

function confirmFeedbackDelete() {
    if (feedbackFormToSubmit) {
        feedbackFormToSubmit.submit(); // Submit the stored form
        closeFeedbackDeleteModal();
    }
}

