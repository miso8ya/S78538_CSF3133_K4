
// Get the registration form and its fields
const form = document.getElementById("registrationForm");

const fields = [
    document.getElementById("name"),
    document.getElementById("email"),
    document.getElementById("phone"),
    document.getElementById("activity")
];

// Get progress bar elements
const progressBar = document.getElementById("progressBar");
const progressText = document.getElementById("progressText");
const progressMessage = document.getElementById("progressMessage");


// Update Progress Bar
function updateProgress() {

    let completed = 0;

    // Check how many fields are filled
    fields.forEach(function(field) {

        if (field.value.trim() !== "") {
            completed++;
        }

    });

    // Each completed field contributes 25%
    let percentage = completed * 25;

    // Update progress bar width
    progressBar.style.width = percentage + "%";

    // Display percentage
    progressText.textContent = percentage + "% Completed";

    // Display message at 100%
    if (percentage === 100) {

        progressMessage.textContent = "Ready to submit!";

    } else {

        progressMessage.textContent = "";

    }
}


// Listen for changes in all form fields
fields.forEach(function(field) {

    field.addEventListener("input", updateProgress);

    field.addEventListener("change", updateProgress);

});


// Form Submission
form.addEventListener("submit", function(event) {

    event.preventDefault();

    if (form.checkValidity()) {

        alert("Registration submitted successfully!");

        form.reset();

        updateProgress();

    } else {

        form.reportValidity();

    }

});


// Initial Progress
updateProgress();
