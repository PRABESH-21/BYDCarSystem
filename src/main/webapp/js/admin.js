/**
 * BYD AutoHub – Admin Panel JavaScript
 */
document.addEventListener('DOMContentLoaded', function () {
    // Auto-dismiss alerts
    document.querySelectorAll('.alert').forEach(function (alert) {
        setTimeout(function () {
            alert.style.transition = 'opacity 0.5s';
            alert.style.opacity    = '0';
            setTimeout(function () { alert.style.display = 'none'; }, 500);
        }, 4000);
    });
});
