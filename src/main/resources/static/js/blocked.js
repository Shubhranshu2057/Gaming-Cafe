
const copyButton = document.getElementById("copyButton");
const supportEmail = document.getElementById("supportEmail");
const copyFeedback = document.getElementById("copyFeedback");

copyButton.addEventListener("click", async () => {
    const email = supportEmail.textContent.trim();

    try {
        await navigator.clipboard.writeText(email);

        copyButton.querySelector("span").textContent = "Copied!";
        copyFeedback.textContent = "Support email copied to clipboard.";

        setTimeout(() => {
            copyButton.querySelector("span").textContent = "Copy";
            copyFeedback.textContent = "";
        }, 2500);

    } catch (error) {
        copyFeedback.textContent = "Unable to copy. Please copy the email manually.";
    }
});
