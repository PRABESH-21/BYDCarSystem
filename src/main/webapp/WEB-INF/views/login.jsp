<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Login – BYD AutoHub" />
<%@ include file="header.jsp" %>

<section class="auth-section">
    <div class="auth-card">
        <div class="auth-header">
            <h1>Welcome Back</h1>
            <p>Login to your BYD AutoHub account</p>
        </div>

        <!-- Success messages -->
        <c:if test="${param.success eq 'registered'}">
            <div class="alert alert-success">Account created successfully! Please log in.</div>
        </c:if>
        <c:if test="${param.success eq 'loggedout'}">
            <div class="alert alert-info">You have been logged out.</div>
        </c:if>
        <c:if test="${param.success eq 'passwordreset'}">
            <div class="alert alert-success">Password reset successfully. Please log in with your new password.</div>
        </c:if>

        <!-- Error -->
        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post" class="auth-form" novalidate>
            <c:if test="${not empty param.redirect}">
                <input type="hidden" name="redirect" value="${param.redirect}">
            </c:if>

            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" required
                       value="${not empty emailVal ? emailVal : (not empty rememberedEmail ? rememberedEmail : '')}"
                       placeholder="you@example.com">
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <div class="input-password-wrap">
                    <input type="password" id="password" name="password" required placeholder="••••••••">
                    <button type="button" class="toggle-password" onclick="togglePassword('password', this)">&#128065;</button>
                </div>
            </div>

            <div class="form-row-between">
                <label class="checkbox-label">
                    <input type="checkbox" name="rememberMe" ${not empty rememberedEmail ? 'checked' : ''}> Remember me
                </label>
                <a href="${pageContext.request.contextPath}/reset-password" class="link-small">Forgot password?</a>
            </div>

            <button type="submit" class="btn btn-primary btn-full">Login</button>
        </form>

        <p class="auth-switch">Don't have an account?
            <a href="${pageContext.request.contextPath}/register">Register here</a>
        </p>
    </div>
</section>

<script>
function togglePassword(id, btn) {
    const input = document.getElementById(id);
    if (input.type === 'password') { input.type = 'text'; btn.textContent = '🙈'; }
    else { input.type = 'password'; btn.textContent = '👁'; }
}
</script>

<%@ include file="footer.jsp" %>
