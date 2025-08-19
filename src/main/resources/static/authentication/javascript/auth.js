function switchForm(className, e) {
    e.preventDefault();
    //smoothly scroll to the top of the page
    window.scrollTo({ top: 0, behavior: 'smooth' });

    const allForms = document.querySelectorAll('article');
    const targetForm = document.querySelector(`article.${className}`);

    allForms.forEach(form => {
        form.classList.remove('active-form');
    });

    targetForm.classList.toggle('active-form');
}

const registerPassword = document.querySelector('form.form-register #register-password');
const registerConfirmPassword = document.querySelector('form.form-register #confirm-password');

registerPassword.addEventListener('input', function () {
    registerConfirmPassword.pattern = `^${this.value}$`;
});
function togglePasswordVisibility(passwordFieldId, toggleIconId) {
    const passwordField = document.getElementById(passwordFieldId);
    const toggleIcon = document.getElementById(toggleIconId);

    if (passwordField.type === "password") {
        passwordField.type = "text";
        toggleIcon.classList.remove('bx-show');
        toggleIcon.classList.add('bx-hide');
    } else {
        passwordField.type = "password";
        toggleIcon.classList.remove('bx-hide');
        toggleIcon.classList.add('bx-show');
    }
}

document.getElementById("toggle-login-password").addEventListener("click", function() {
    togglePasswordVisibility('login-password', 'toggle-login-password');
});