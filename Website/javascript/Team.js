document.addEventListener("DOMContentLoaded", () => {
    const carousel = document.querySelector('.carousel');
    const nextBtn = document.getElementById('next');
    const prevBtn = document.getElementById('prev');

    nextBtn.addEventListener('click', () => {
        carousel.scrollBy({ left: 600, behavior: 'smooth' });
    });

    prevBtn.addEventListener('click', () => {
        carousel.scrollBy({ left: -600, behavior: 'smooth' });
    });
});


document.addEventListener("DOMContentLoaded", () => {
    const dropdowns = document.querySelectorAll(".js-dropdown");

    dropdowns.forEach(dropdown => {
        const toggle = dropdown.querySelector(".dropdown-toggle");
        const menu = dropdown.querySelector(".dropdown-menu");

        toggle.addEventListener("click", () => {
            menu.classList.toggle("show");
        });

        // Optional: close if clicking outside
        document.addEventListener("click", (e) => {
            if (!dropdown.contains(e.target)) {
                menu.classList.remove("show");
            }
        });
    });
});