<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${not empty pageTitle ? pageTitle : 'Admin – BYD AutoHub'}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/admin.css">
</head>
<body class="admin-body">
<div class="admin-layout">

    <!-- Sidebar -->
    <aside class="admin-sidebar">
        <div class="admin-logo">
            <span class="logo-byd">BYD</span><span class="logo-sub"> Admin</span>
        </div>
        <nav class="admin-nav">
            <a href="${pageContext.request.contextPath}/admin/dashboard"
               class="${pageTitle eq 'Dashboard' ? 'active' : ''}">&#128202; Dashboard</a>
            <a href="${pageContext.request.contextPath}/admin/cars"
               class="${pageTitle eq 'Manage Cars' ? 'active' : ''}">&#128664; Cars</a>
            <a href="${pageContext.request.contextPath}/admin/users"
               class="${pageTitle eq 'Manage Users' ? 'active' : ''}">&#128100; Users</a>
            <a href="${pageContext.request.contextPath}/admin/orders"
               class="${pageTitle eq 'Manage Orders' ? 'active' : ''}">&#128203; Orders</a>
            <hr class="nav-divider">
            <a href="${pageContext.request.contextPath}/home">&#127968; Front Site</a>
            <a href="${pageContext.request.contextPath}/logout" class="nav-logout">&#128682; Logout</a>
        </nav>
    </aside>

    <!-- Main Content -->
    <div class="admin-content">
        <header class="admin-topbar">
            <h1>${pageTitle}</h1>
            <div class="admin-user">
                &#128100; ${sessionScope.loggedUser.fullName}
            </div>
        </header>
        <div class="admin-body-content">
