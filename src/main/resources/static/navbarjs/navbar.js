document.addEventListener('DOMContentLoaded', () => {
    const menuToggle = document.querySelector('.menu-toggle');
    const slideNavbar = document.querySelector('.slide-navbar');
    const menuLinks = document.querySelectorAll('.slide-navbar ul li a');


    menuToggle.addEventListener('click', () => {
        slideNavbar.classList.toggle('show');
    });


    menuLinks.forEach((link) => {
        link.addEventListener('click', () => {
            slideNavbar.classList.remove('show');
        });
    });
});


//=======================================================

// confirmation.js
//
// // Show the modal
// function showModal() {
//     document.getElementById("confirmModal").style.display = "block";
// }
//
// // Close the modal
// function closeModal() {
//     document.getElementById("confirmModal").style.display = "none";
// }
//
// // Submit the form
// function submitForm() {
//     document.getElementById("feedbackForm").submit();
// }
// function showFeedbackConfirmation() {
//     const senderName = document.getElementById("name").value; // Get the sender's name from the form
//     const confirmationMessage = `Thank you, ${senderName}! We have received your feedback.`;
//
//     // Update the message in the confirmation modal
//     document.getElementById("confirmationMessage").innerText = confirmationMessage;
//
//     // Display the confirmation modal
//     const confirmationModal = document.getElementById("feedbackConfirmationModal");
//     confirmationModal.style.display = "block";
// }
//
// // Close the feedback confirmation modal
// function closeConfirmationModal() {
//     const confirmationModal = document.getElementById("feedbackConfirmationModal");
//     confirmationModal.style.display = "none";
// }
// function playSound() {
//     const audio = new Audio('/sounds/notification.mp3'); // Path to your sound file
//     audio.play(); // Play the sound
// }
// // Show the envelope animation
// function showEnvelopeAnimation() {
//     playSound();
//     const envelope = document.getElementById("envelope");
//     envelope.style.display = "block"; // Make the envelope visible
//
//     // Hide the envelope after the animation completes
//     setTimeout(() => {
//         envelope.style.display = "none";
//     }, 2000); // Matches the 2s duration of the animation
// }
//
// // Trigger the animation and submit the form
// function submitFormWithAnimation() {
//     closeModal(); // Close the confirmation modal immediately
//     showEnvelopeAnimation(); // Trigger the envelope animation
//
//     // After the envelope animation, show the feedback confirmation
//     setTimeout(() => {
//         showFeedbackConfirmation(); // Show the feedback confirmation modal
//     }, 2000); // Delay to match the envelope animation duration
// }
// function clearFormOnLoad() {
//     const form = document.getElementById("feedbackForm");
//     if (form) {
//         form.reset(); // Clears all input and textarea fields
//     }
// }
//
// // Call the function when the page loads
// window.onload = clearFormOnLoad;