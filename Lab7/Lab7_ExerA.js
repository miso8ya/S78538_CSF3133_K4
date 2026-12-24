
// Automatic Slideshow
let slideIndex = 0;

function showSlides() {

    let slides = document.getElementsByClassName("slide");

    for (let i = 0; i < slides.length; i++) {
        slides[i].style.display = "none";
    }

    slideIndex++;

    if (slideIndex > slides.length) {
        slideIndex = 1;
    }

    slides[slideIndex - 1].style.display = "block";

    setTimeout(showSlides, 3000);
}

showSlides();


// Volunteer Registration Progress
let progress = 0;

const joinButton = document.getElementById("join");
const resetButton = document.getElementById("reset");
const bar = document.getElementById("bar");
const percentage = document.getElementById("percentage");
const fullMessage = document.getElementById("fullMessage");

joinButton.addEventListener("click", function() {

    if (progress < 100) {

        progress += 10;

        if (progress >= 100) {
            progress = 100;
            fullMessage.textContent = "Registration full!";
            joinButton.disabled = true;
        }

        bar.style.width = progress + "%";
        percentage.textContent = progress + "%";
    }

});


// Reset Progress
resetButton.addEventListener("click", function() {

    progress = 0;

    bar.style.width = "0%";
    percentage.textContent = "0%";

    fullMessage.textContent = "";

    joinButton.disabled = false;

});


// Independent FAQ Collapsible Sections
const collapsibles = document.querySelectorAll(".collapsible");

collapsibles.forEach(function(button) {

    button.addEventListener("click", function() {

        const panel = this.nextElementSibling;

        if (panel.style.display === "block") {

            panel.style.display = "none";

        } else {

            panel.style.display = "block";

        }

    });

});
