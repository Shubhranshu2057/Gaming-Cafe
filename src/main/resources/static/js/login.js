
const passwordInput = document.getElementById("password");
const passwordToggle = document.getElementById("passwordToggle");

// Toggle password visibility
passwordToggle.addEventListener("click", () => {
    const isVisible = passwordInput.type === "text";

    passwordInput.type = isVisible ? "password" : "text";

    passwordToggle.classList.toggle("active", !isVisible);

    passwordToggle.setAttribute(
        "aria-label",
        isVisible ? "Show password" : "Hide password"
    );

    passwordToggle.setAttribute("aria-pressed", String(!isVisible));
});
