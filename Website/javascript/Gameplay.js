window.addEventListener('scroll', function() {
    const cards = document.querySelectorAll('.card1, .card2, .card3, .card4');
    cards.forEach(card => {
        const rect = card.getBoundingClientRect();
        if (rect.top < window.innerHeight - 100) {
            card.classList.add('visible');
        }
    });
});