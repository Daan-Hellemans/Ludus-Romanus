document.addEventListener("DOMContentLoaded", () => {
    // --- Carousel logic ---
    const carousel = document.querySelector('.carousel');
    const nextBtn = document.getElementById('next');
    const prevBtn = document.getElementById('prev');

    nextBtn?.addEventListener('click', () => {
        carousel.scrollBy({left: 600, behavior: 'smooth'});
    });

    prevBtn?.addEventListener('click', () => {
        carousel.scrollBy({left: -600, behavior: 'smooth'});
    });

    // --- Dropdown & Submenu logic ---
    const dropdownToggle = document.querySelector('.dropdown-toggle');
    const dropdownMenu = document.querySelector('.dropdown-menu');

    dropdownToggle.addEventListener('click', (e) => {
        e.stopPropagation();
        dropdownMenu.classList.toggle('show');
    });

    const submenuTriggers = document.querySelectorAll('.dropdown-item > a');

    submenuTriggers.forEach(trigger => {
        trigger.addEventListener('click', (e) => {
            e.preventDefault();
            e.stopPropagation();

            const submenu = trigger.nextElementSibling;

            // Close all other submenus
            document.querySelectorAll('.submenu').forEach(sm => {
                if (sm !== submenu) sm.style.display = 'none';
            });

            // Toggle this one
            if (submenu) {
                submenu.style.display = submenu.style.display === 'block' ? 'none' : 'block';
            }
        });
    });

    // --- Close all menus on outside click ---
    document.addEventListener('click', () => {
        dropdownMenu.classList.remove('show');
        document.querySelectorAll('.submenu').forEach(sm => {
            sm.style.display = 'none';
        });
    });
});

