document.addEventListener('DOMContentLoaded', () => {
    // Handle each carousel independently
    const carousels = document.querySelectorAll('.banner');

    carousels.forEach(carousel => {
        let current = 0; // Unique index for each carousel
        const slides = carousel.querySelectorAll('.slide'); // Slides within this specific carousel
        const totalSlides = slides.length;

        // Set CSS variable for total slides dynamically
        carousel.style.setProperty('--total-slides', totalSlides);

        // Function to update the carousel slides
        function updateCarousel() {
            slides.forEach((slide, index) => {
                const offset = (index - current + totalSlides) % totalSlides;
                const normalizedOffset = offset <= totalSlides / 2 ? offset : offset - totalSlides;

                slide.style.setProperty('--i', normalizedOffset);
                slide.style.zIndex = totalSlides - Math.abs(normalizedOffset);
                slide.style.opacity = normalizedOffset === 0 ? '1' : '0.5';
            });
        }

        // Adding event listener to the "Prev" button within this specific carousel
        const prevButton = carousel.querySelector('.prev');
        prevButton.addEventListener('click', () => {
            current = (current + 1) % totalSlides;
            updateCarousel();
        });

        // Adding event listener to the "Next" button within this specific carousel
        const nextButton = carousel.querySelector('.next');
        nextButton.addEventListener('click', () => {
            current = (current - 1 + totalSlides) % totalSlides;
            updateCarousel();
        });

        // Initial update to set up the carousel
        updateCarousel();

        // Additional code for dragging functionality
        let isDragging = false;
        let startX = 0;

        const carouselContainer = carousel.querySelector('.carousel');

        // Mouse events
        carouselContainer.addEventListener('mousedown', (e) => {
            isDragging = true;
            startX = e.clientX;
            carouselContainer.style.cursor = 'grabbing';
        });

        carouselContainer.addEventListener('mousemove', (e) => {
            if (!isDragging) return;

            const diffX = e.clientX - startX;

            if (Math.abs(diffX) > 50) {
                if (diffX > 0) {
                    current = (current - 1 + totalSlides) % totalSlides;
                } else {
                    current = (current + 1) % totalSlides;
                }
                updateCarousel();
                startX = e.clientX;
            }
        });

        carouselContainer.addEventListener('mouseup', () => {
            isDragging = false;
            carouselContainer.style.cursor = 'grab';
        });

        carouselContainer.addEventListener('mouseleave', () => {
            isDragging = false;
            carouselContainer.style.cursor = 'grab';
        });

        // Touch events
        carouselContainer.addEventListener('touchstart', (e) => {
            isDragging = true;
            startX = e.touches[0].clientX;
        });

        carouselContainer.addEventListener('touchmove', (e) => {
            if (!isDragging) return;

            const diffX = e.touches[0].clientX - startX;

            if (Math.abs(diffX) > 50) {
                if (diffX > 0) {
                    current = (current - 1 + totalSlides) % totalSlides;
                } else {
                    current = (current + 1) % totalSlides;
                }
                updateCarousel();
                startX = e.touches[0].clientX;
            }
        });

        carouselContainer.addEventListener('touchend', () => {
            isDragging = false;
        });

        carouselContainer.style.cursor = 'grab';
    });
});



function smoothScroll(targetSelector, duration) {
    const target = document.querySelector(targetSelector);
    const targetPosition = target.getBoundingClientRect().top + window.scrollY;
    const startPosition = window.scrollY;
    let startTime = null;

    function animation(currentTime) {
        if (startTime === null) startTime = currentTime;
        const elapsed = currentTime - startTime;
        const ease = easeInOutQuad(elapsed, startPosition, targetPosition - startPosition, duration);
        window.scrollTo(0, ease);

        if (elapsed < duration) requestAnimationFrame(animation);
    }

    function easeInOutQuad(t, b, c, d) {
        t /= d / 2;
        if (t < 1) return (c / 2) * t * t + b;
        t--;
        return (-c / 2) * (t * (t - 2) - 1) + b;
    }

    requestAnimationFrame(animation);
}

document.addEventListener('DOMContentLoaded', () => {
    document.querySelector(".intro-section").classList.add("loaded");
    const links = document.querySelectorAll('.banner-list a');

    links.forEach(link => {
        link.addEventListener('click', (e) => {
            e.preventDefault();


            const targetSelector = link.getAttribute('href');
            smoothScroll(targetSelector, 1000);


            links.forEach(link => link.classList.remove('active'));


            link.classList.add('active');
        });
    });
});

