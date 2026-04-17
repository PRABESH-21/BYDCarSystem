<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Error – BYD AutoHub" />
<%@ include file="header.jsp" %>

<section class="auth-section">
    <div class="auth-card" style="text-align:center">
        <div style="font-size:4rem; margin-bottom:1rem">&#9888;</div>
        <h1>${pageContext.errorData.statusCode == 404 ? '404 – Page Not Found' : 'Something Went Wrong'}</h1>
        <p>${pageContext.errorData.statusCode == 404
            ? 'The page you are looking for does not exist.'
            : 'An unexpected error occurred. Please try again.'}</p>
        <br>
        <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Go Home</a>
    </div>
</section>

<%@ include file="footer.jsp" %>
