document.addEventListener("DOMContentLoaded", () => {
    const carousel = document.querySelector('.carousel');
    const nextBtn = document.getElementById('next');
    const prevBtn = document.getElementById('prev');

    nextBtn?.addEventListener('click', () => {
        carousel.scrollBy({left: 600, behavior: 'smooth'});
    });

    prevBtn?.addEventListener('click', () => {
        carousel.scrollBy({left: -600, behavior: 'smooth'});
    });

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

            document.querySelectorAll('.submenu').forEach(sm => {
                if (sm !== submenu) sm.style.display = 'none';
            });

            if (submenu) {
                submenu.style.display = submenu.style.display === 'block' ? 'none' : 'block';
            }
        });
    });

    document.addEventListener('click', () => {
        dropdownMenu.classList.remove('show');
        document.querySelectorAll('.submenu').forEach(sm => {
            sm.style.display = 'none';
        });
    });
});

