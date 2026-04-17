<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<c:set var="pageTitle" value="Dashboard" />
<%@ include file="admin-header.jsp" %>

<c:if test="${not empty param.error}">
    <div class="alert alert-error">Action failed. Please try again.</div>
</c:if>

<!-- Stat Cards -->
<div class="stats-grid">
    <div class="stat-card stat-blue">
        <div class="stat-icon">&#128664;</div>
        <div class="stat-info">
            <h3>${totalCars}</h3>
            <p>Total Cars</p>
        </div>
    </div>
    <div class="stat-card stat-green">
        <div class="stat-icon">&#128100;</div>
        <div class="stat-info">
            <h3>${totalUsers}</h3>
            <p>Registered Users</p>
        </div>
    </div>
    <div class="stat-card stat-orange">
        <div class="stat-icon">&#128666;</div>
        <div class="stat-info">
            <h3>${totalPurchases}</h3>
            <p>Purchase Orders</p>
        </div>
    </div>
    <div class="stat-card stat-purple">
        <div class="stat-icon">&#128663;</div>
        <div class="stat-info">
            <h3>${totalRentals}</h3>
            <p>Rental Bookings</p>
        </div>
    </div>
</div>

<!-- Recent Orders -->
<div class="admin-card">
    <div class="admin-card-header">
        <h2>Recent Purchase Orders</h2>
        <a href="${pageContext.request.contextPath}/admin/orders" class="btn btn-sm btn-outline">View All</a>
    </div>
    <div class="table-responsive">
        <table class="data-table">
            <thead>
                <tr>
                    <th>Order #</th>
                    <th>Customer</th>
                    <th>Model</th>
                    <th>Amount</th>
                    <th>Date</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="order" items="${recentPurchases}" begin="0" end="9">
                    <tr>
                        <td>#${order.orderId}</td>
                        <td>${order.userFullName}</td>
                        <td>${order.carModelName}</td>
                        <td>$<fmt:formatNumber value="${order.totalAmount}" pattern="#,##0.00"/></td>
                        <td><fmt:formatDate value="${order.orderDate}" pattern="dd MMM yyyy"/></td>
                        <td><span class="status-badge status-${order.status}">${order.status}</span></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty recentPurchases}">
                    <tr><td colspan="6" class="text-center">No orders yet.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<!-- Quick Links -->
<div class="quick-links">
    <a href="${pageContext.request.contextPath}/admin/cars"   class="quick-link">&#128664; Manage Cars</a>
    <a href="${pageContext.request.contextPath}/admin/users"  class="quick-link">&#128100; Manage Users</a>
    <a href="${pageContext.request.contextPath}/admin/orders" class="quick-link">&#128203; Manage Orders</a>
</div>

<%@ include file="admin-footer.jsp" %>
