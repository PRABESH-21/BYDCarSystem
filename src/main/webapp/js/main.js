/**
 * BYD AutoHub – Main JavaScript
 * CS5003NI Coursework
 * Used only for UI enhancement; all core logic is server-side Java.
 */

document.addEventListener('DOMContentLoaded', function () {

    // ---- Mobile navigation toggle ----
    const toggle = document.getElementById('navToggle');
    const nav    = document.getElementById('mainNav');
    if (toggle && nav) {
        toggle.addEventListener('click', function () {
            nav.classList.toggle('open');
            this.setAttribute('aria-expanded', nav.classList.contains('open'));
        });

        // Close nav when clicking outside
        document.addEventListener('click', function (e) {
            if (!nav.contains(e.target) && !toggle.contains(e.target)) {
                nav.classList.remove('open');
            }
        });
    }

    // ---- Auto-dismiss alerts after 5 seconds ----
    document.querySelectorAll('.alert').forEach(function (alert) {
        setTimeout(function () {
            alert.style.transition = 'opacity 0.5s ease';
            alert.style.opacity    = '0';
            setTimeout(function () { alert.style.display = 'none'; }, 500);
        }, 5000);
    });

    // ---- Highlight active nav link ----
    const currentPath = window.location.pathname;
    document.querySelectorAll('.main-nav a').forEach(function (link) {
        const href = link.getAttribute('href');
        if (href && currentPath.endsWith(href)) {
            link.style.color = '#00a0e3';
        }
    });
});
