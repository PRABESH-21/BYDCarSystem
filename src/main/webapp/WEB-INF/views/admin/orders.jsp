<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<c:set var="pageTitle" value="Manage Orders" />
<%@ include file="admin-header.jsp" %>

<c:if test="${not empty param.success}">
    <div class="alert alert-success">Order status updated.</div>
</c:if>

<!-- Purchase Orders -->
<div class="admin-card">
    <div class="admin-card-header">
        <h2>&#128666; Purchase Orders</h2>
        <span class="badge-count">${purchaseOrders.size()}</span>
    </div>
    <div class="table-responsive">
        <table class="data-table">
            <thead>
                <tr>
                    <th>Order #</th><th>Customer</th><th>Email</th><th>Model</th>
                    <th>Amount</th><th>Payment</th><th>Date</th><th>Status</th><th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="order" items="${purchaseOrders}">
                    <tr>
                        <td>#${order.orderId}</td>
                        <td>${order.userFullName}</td>
                        <td>${order.userEmail}</td>
                        <td>${order.carModelName}</td>
                        <td>$<fmt:formatNumber value="${order.totalAmount}" pattern="#,##0.00"/></td>
                        <td>${order.paymentMethod}</td>
                        <td><fmt:formatDate value="${order.orderDate}" pattern="dd MMM yyyy"/></td>
                        <td><span class="status-badge status-${order.status}">${order.status}</span></td>
                        <td>
                            <form method="post" action="${pageContext.request.contextPath}/admin/orders"
                                  class="inline-form">
                                <input type="hidden" name="action"  value="update">
                                <input type="hidden" name="type"    value="purchase">
                                <input type="hidden" name="orderId" value="${order.orderId}">
                                <select name="status" class="select-sm">
                                    <option value="pending"   ${order.status eq 'pending'   ? 'selected' : ''}>Pending</option>
                                    <option value="confirmed" ${order.status eq 'confirmed' ? 'selected' : ''}>Confirmed</option>
                                    <option value="cancelled" ${order.status eq 'cancelled' ? 'selected' : ''}>Cancelled</option>
                                </select>
                                <button type="submit" class="btn btn-sm btn-primary">Update</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty purchaseOrders}">
                    <tr><td colspan="9" class="text-center">No purchase orders yet.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<!-- Rental Orders -->
<div class="admin-card" style="margin-top:2rem">
    <div class="admin-card-header">
        <h2>&#128663; Rental Orders</h2>
        <span class="badge-count">${rentalOrders.size()}</span>
    </div>
    <div class="table-responsive">
        <table class="data-table">
            <thead>
                <tr>
                    <th>Rental #</th><th>Customer</th><th>Model</th>
                    <th>Start</th><th>End</th><th>Days</th><th>Total</th>
                    <th>Status</th><th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="rental" items="${rentalOrders}">
                    <tr>
                        <td>#${rental.rentalId}</td>
                        <td>${rental.userFullName}</td>
                        <td>${rental.carModelName}</td>
                        <td><fmt:formatDate value="${rental.startDate}" pattern="dd MMM yyyy"/></td>
                        <td><fmt:formatDate value="${rental.endDate}"   pattern="dd MMM yyyy"/></td>
                        <td>${rental.totalDays}</td>
                        <td>$<fmt:formatNumber value="${rental.totalAmount}" pattern="#,##0.00"/></td>
                        <td><span class="status-badge status-${rental.status}">${rental.status}</span></td>
                        <td>
                            <form method="post" action="${pageContext.request.contextPath}/admin/orders"
                                  class="inline-form">
                                <input type="hidden" name="action"   value="update">
                                <input type="hidden" name="type"     value="rental">
                                <input type="hidden" name="rentalId" value="${rental.rentalId}">
                                <select name="status" class="select-sm">
                                    <option value="pending"   ${rental.status eq 'pending'   ? 'selected' : ''}>Pending</option>
                                    <option value="active"    ${rental.status eq 'active'    ? 'selected' : ''}>Active</option>
                                    <option value="completed" ${rental.status eq 'completed' ? 'selected' : ''}>Completed</option>
                                    <option value="cancelled" ${rental.status eq 'cancelled' ? 'selected' : ''}>Cancelled</option>
                                </select>
                                <button type="submit" class="btn btn-sm btn-primary">Update</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty rentalOrders}">
                    <tr><td colspan="9" class="text-center">No rental orders yet.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="admin-footer.jsp" %>
