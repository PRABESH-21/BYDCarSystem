<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Reset Password – BYD AutoHub" />
<%@ include file="header.jsp" %>

<section class="auth-section">
    <div class="auth-card">
        <div class="auth-header">
            <h1>Reset Password</h1>
            <p>
                <c:choose>
                    <c:when test="${step == 2}">Enter your new password below</c:when>
                    <c:otherwise>Enter your registered email address</c:otherwise>
                </c:choose>
            </p>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>
        <c:if test="${not empty success}">
            <div class="alert alert-success">${success}</div>
        </c:if>

        <c:choose>
            <%-- STEP 1: request token --%>
            <c:when test="${step == 1 || empty step}">
                <form action="${pageContext.request.contextPath}/reset-password" method="post" class="auth-form">
                    <input type="hidden" name="step" value="1">
                    <div class="form-group">
                        <label for="email">Email Address</label>
                        <input type="email" id="email" name="email" required placeholder="your@email.com">
                    </div>
                    <button type="submit" class="btn btn-primary btn-full">Send Reset Token</button>
                </form>
            </c:when>

            <%-- STEP 2: apply new password --%>
            <c:when test="${step == 2}">
                <%-- Show token for demo (in production this would be sent via email) --%>
                <c:if test="${not empty token && not empty success}">
                    <div class="alert alert-info">
                        <strong>Demo Token (copy this):</strong><br>
                        <code style="word-break:break-all">${token}</code>
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/reset-password" method="post"
                      class="auth-form" id="resetForm">
                    <input type="hidden" name="step" value="2">

                    <div class="form-group">
                        <label for="token">Reset Token</label>
                        <input type="text" id="token" name="token" required
                               value="${not empty token ? token : ''}"
                               placeholder="Paste your reset token">
                    </div>

                    <div class="form-group">
                        <label for="newPassword">New Password</label>
                        <div class="input-password-wrap">
                            <input type="password" id="newPassword" name="newPassword" required
                                   placeholder="Min. 8 chars, uppercase, digit, special">
                            <button type="button" class="toggle-password" onclick="togglePassword('newPassword', this)">&#128065;</button>
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="confirmPassword">Confirm New Password</label>
                        <div class="input-password-wrap">
                            <input type="password" id="confirmPassword" name="confirmPassword" required
                                   placeholder="Repeat new password">
                            <button type="button" class="toggle-password" onclick="togglePassword('confirmPassword', this)">&#128065;</button>
                        </div>
                        <span class="field-hint" id="matchMsg"></span>
                    </div>

                    <button type="submit" class="btn btn-primary btn-full">Reset Password</button>
                </form>
            </c:when>
        </c:choose>

        <p class="auth-switch">
            <a href="${pageContext.request.contextPath}/login">← Back to Login</a>
        </p>
    </div>
</section>

<script>
function togglePassword(id, btn) {
    const input = document.getElementById(id);
    if (input.type === 'password') { input.type = 'text'; btn.textContent = '🙈'; }
    else { input.type = 'password'; btn.textContent = '👁'; }
}
const cp = document.getElementById('confirmPassword');
if (cp) {
    cp.addEventListener('input', function() {
        const msg = document.getElementById('matchMsg');
        if (this.value === document.getElementById('newPassword').value) {
            msg.textContent = '✔ Passwords match'; msg.style.color = 'var(--success)';
        } else {
            msg.textContent = '✖ Do not match'; msg.style.color = 'var(--danger)';
        }
    });
}
</script>

<%@ include file="footer.jsp" %>
