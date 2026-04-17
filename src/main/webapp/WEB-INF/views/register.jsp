<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Register – BYD AutoHub" />
<%@ include file="header.jsp" %>

<section class="auth-section">
    <div class="auth-card auth-card-wide">
        <div class="auth-header">
            <h1>Create Account</h1>
            <p>Join BYD AutoHub – Nepal's premier EV platform</p>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register" method="post"
              class="auth-form" id="registerForm" novalidate>

            <div class="form-group">
                <label for="fullName">Full Name</label>
                <input type="text" id="fullName" name="fullName" required
                       value="${not empty fullName ? fullName : ''}"
                       placeholder="e.g. Arjun Sharma"
                       pattern="[A-Za-z ]{2,100}"
                       title="Name must contain letters only (no numbers or special characters)">
                <span class="field-hint">Letters and spaces only</span>
            </div>

            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" required
                       value="${not empty emailVal ? emailVal : ''}"
                       placeholder="you@example.com">
            </div>

            <div class="form-group">
                <label for="phone">Phone Number</label>
                <input type="tel" id="phone" name="phone" required
                       value="${not empty phoneVal ? phoneVal : ''}"
                       placeholder="9841XXXXXX"
                       pattern="[0-9]{7,15}"
                       title="Phone must contain only digits (7-15 characters)">
                <span class="field-hint">Digits only, 7–15 characters</span>
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <div class="input-password-wrap">
                    <input type="password" id="password" name="password" required
                           placeholder="Min. 8 chars, uppercase, digit, special char">
                    <button type="button" class="toggle-password" onclick="togglePassword('password', this)">&#128065;</button>
                </div>
                <div class="password-strength" id="strengthBar"></div>
            </div>

            <div class="form-group">
                <label for="confirmPassword">Confirm Password</label>
                <div class="input-password-wrap">
                    <input type="password" id="confirmPassword" name="confirmPassword" required
                           placeholder="Repeat your password">
                    <button type="button" class="toggle-password" onclick="togglePassword('confirmPassword', this)">&#128065;</button>
                </div>
                <span class="field-hint" id="matchMsg"></span>
            </div>

            <button type="submit" class="btn btn-primary btn-full">Create Account</button>
        </form>

        <p class="auth-switch">Already have an account?
            <a href="${pageContext.request.contextPath}/login">Login here</a>
        </p>
    </div>
</section>

<script>
function togglePassword(id, btn) {
    const input = document.getElementById(id);
    if (input.type === 'password') { input.type = 'text'; btn.textContent = '🙈'; }
    else { input.type = 'password'; btn.textContent = '👁'; }
}

// Live password strength
document.getElementById('password').addEventListener('input', function() {
    const val = this.value;
    const bar = document.getElementById('strengthBar');
    let score = 0;
    if (val.length >= 8) score++;
    if (/[A-Z]/.test(val)) score++;
    if (/\d/.test(val)) score++;
    if (/[@$!%*?&]/.test(val)) score++;
    const labels = ['', 'Weak', 'Fair', 'Good', 'Strong'];
    const classes = ['', 'strength-weak', 'strength-fair', 'strength-good', 'strength-strong'];
    bar.textContent = score > 0 ? labels[score] : '';
    bar.className = 'password-strength ' + (score > 0 ? classes[score] : '');
});

// Live confirm match
document.getElementById('confirmPassword').addEventListener('input', function() {
    const msg = document.getElementById('matchMsg');
    if (this.value === document.getElementById('password').value) {
        msg.textContent = '✔ Passwords match'; msg.style.color = 'var(--success)';
    } else {
        msg.textContent = '✖ Passwords do not match'; msg.style.color = 'var(--danger)';
    }
});

// Client-side validation before submit
document.getElementById('registerForm').addEventListener('submit', function(e) {
    const name = document.getElementById('fullName').value.trim();
    if (/\d/.test(name)) {
        e.preventDefault();
        alert('Full name must contain letters only — no numbers allowed.');
        document.getElementById('fullName').focus();
    }
});
</script>

<%@ include file="footer.jsp" %>
