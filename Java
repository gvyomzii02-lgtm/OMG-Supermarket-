// script.js - menu, dark mode, tagline, slider and button animation

// 1. Menu toggle (small screens)
const menuButton = document.getElementById("menu-button");
const menuList = document.getElementById("menu-list");

menuButton.addEventListener("click", function () {
    menuList.classList.toggle("open");
});

// 2. Dark / light switch
const themeButton = document.getElementById("theme-button");

themeButton.addEventListener("click", function () {
    document.body.classList.toggle("darkmode");
    if (document.body.classList.contains("darkmode")) {
        themeButton.textContent = "Light";
    } else {
        themeButton.textContent = "Dark";
    }
});

// 3. Rotating tagline (Home page only)
const tagline = document.getElementById("tagline");

if (tagline !== null) {
    const lines = [
        "Branded Products on Offers",
        "Shop Smart... Save Smart!",
        "Quality Bhi... Savings Bhi!",
        "Kapde se Kirana tak, Sab Kuch Discount Par!",
        "Zyada Bachat... Zyada Khushiyan!"
    ];
    let lineIndex = 0;

    setInterval(function () {
        lineIndex = (lineIndex + 1) % lines.length;
        tagline.textContent = lines[lineIndex];
    }, 3000);
}

// 4. Deals slider (Home page only)
const slides = document.querySelectorAll(".slide");

if (slides.length > 0) {
    let current = 0;

    // show one slide and hide the others
    function showSlide(number) {
        for (const slide of slides) {
            slide.classList.remove("show");
        }
        slides[number].classList.add("show");
    }

    document.getElementById("next-button").addEventListener("click", function () {
        current = (current + 1) % slides.length;
        showSlide(current);
    });

    document.getElementById("prev-button").addEventListener("click", function () {
        current = (current - 1 + slides.length) % slides.length;
        showSlide(current);
    });

    // automatic sliding every 4 seconds
    setInterval(function () {
        current = (current + 1) % slides.length;
        showSlide(current);
    }, 4000);
}

// 5. Buttons pop whenever the page is scrolled
const allButtons = document.querySelectorAll(".btn-big, .small-btn, .sticky-insta");
let waiting = false;

window.addEventListener("scroll", function () {
    if (waiting === false) {
        waiting = true;
        for (const button of allButtons) {
            button.classList.add("pop");
        }
        // remove the class after the animation so it can play again
        setTimeout(function () {
            for (const button of allButtons) {
                button.classList.remove("pop");
            }
            waiting = false;
        }, 700);
    }
});
