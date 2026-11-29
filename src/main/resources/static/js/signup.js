
const signupForm = document.getElementById("signupForm");

const passwordInput = document.getElementById("password");
const confirmPasswordInput = document.getElementById("confirmPassword");

const confirmError = document.getElementById("confirmError");

const submitButton = document.getElementById("submitButton");
const formStatus = document.getElementById("formStatus");

const strengthBars = document.querySelector(".strength-bars");
const strengthText = document.getElementById("strengthText");

// Password visibility
document.querySelectorAll(".password-toggle").forEach(button => {
    button.addEventListener("click", () => {
        const input = document.getElementById(button.dataset.target);
        const isVisible = input.type === "text";

        input.type = isVisible ? "password" : "text";

        button.classList.toggle("active", !isVisible);

        button.setAttribute(
            "aria-label",
            isVisible ? "Show password" : "Hide password"
        );
    });
});

// Password strength
passwordInput.addEventListener("input", () => {
    const password = passwordInput.value;

    let score = 0;

    if (password.length >= 8) score++;
    if (/[A-Z]/.test(password)) score++;
    if (/[0-9]/.test(password)) score++;
    if (/[^A-Za-z0-9]/.test(password)) score++;

    const levels = ["", "weak", "medium", "strong", "very-strong"];
    const labels = [
        "Password strength",
        "Weak password",
        "Fair password",
        "Strong password",
        "Very strong"
    ];

    strengthBars.className = "strength-bars";

    if (score > 0) {
        strengthBars.classList.add(levels[score]);
    }

    strengthText.textContent = labels[score];
});

// Confirm password validation
function validatePasswordMatch() {
    if (!confirmPasswordInput.value) {
        confirmError.textContent = "Please confirm your password.";
        return false;
    }

    if (passwordInput.value !== confirmPasswordInput.value) {
        confirmError.textContent = "Passwords do not match.";
        return false;
    }

    confirmError.textContent = "";
    return true;
}

confirmPasswordInput.addEventListener("input", () => {
    if (confirmPasswordInput.value) {
        validatePasswordMatch();
    } else {
        confirmError.textContent = "";
    }
});

// Loading state
signupForm.addEventListener("submit", (event) => {
    if (!signupForm.checkValidity()) {
        return;
    }

    if (!validatePasswordMatch()) {
        event.preventDefault();
        confirmPasswordInput.focus();
        return;
    }

    submitButton.disabled = true;
    submitButton.classList.add("loading");

    submitButton.querySelector(".button-text").textContent = "Creating account...";

    formStatus.textContent = "";
});
