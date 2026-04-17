<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${not empty pageTitle ? pageTitle : 'BYD Car System'}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header class="site-header">
    <div class="header-inner">
        <a href="${pageContext.request.contextPath}/home" class="logo">
            <span class="logo-byd">BYD</span><span class="logo-sub"> AutoHub</span>
        </a>

        <button class="nav-toggle" id="navToggle" aria-label="Toggle navigation">&#9776;</button>

        <nav class="main-nav" id="mainNav">
            <a href="${pageContext.request.contextPath}/home">Home</a>
            <a href="${pageContext.request.contextPath}/buy">Buy</a>
            <a href="${pageContext.request.contextPath}/rent">Rent</a>
            <a href="${pageContext.request.contextPath}/cars">All Models</a>

            <c:choose>
                <c:when test="${not empty sessionScope.loggedUser}">
                    <c:if test="${sessionScope.loggedUser.admin}">
                        <a href="${pageContext.request.contextPath}/admin/dashboard" class="nav-admin">Admin</a>
                    </c:if>
                    <a href="${pageContext.request.contextPath}/customer/profile">My Account</a>
                    <a href="${pageContext.request.contextPath}/logout" class="btn-nav-logout">Logout</a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/login"    class="btn-nav">Login</a>
                    <a href="${pageContext.request.contextPath}/register" class="btn-nav-outline">Register</a>
                </c:otherwise>
            </c:choose>
        </nav>
    </div>
</header>

<main class="page-main">
