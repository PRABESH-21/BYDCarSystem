<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<c:set var="pageTitle" value="Manage Users" />
<%@ include file="admin-header.jsp" %>

<c:if test="${not empty param.success}">
    <div class="alert alert-success">User updated successfully.</div>
</c:if>

<div class="admin-card">
    <div class="admin-card-header">
        <h2>Registered Users</h2>
        <span class="badge-count">${users.size()} users</span>
    </div>
    <div class="table-responsive">
        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Full Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Role</th>
                    <th>Status</th>
                    <th>Attempts</th>
                    <th>Registered</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="user" items="${users}">
                    <tr>
                        <td>${user.userId}</td>
                        <td><strong>${user.fullName}</strong></td>
                        <td>${user.email}</td>
                        <td>${user.phone}</td>
                        <td>
                            <span class="status-badge ${user.admin ? 'status-active' : 'status-pending'}">
                                ${user.role}
                            </span>
                        </td>
                        <td>
                            <span class="status-badge ${user.locked ? 'status-cancelled' : 'status-confirmed'}">
                                ${user.locked ? 'Locked' : 'Active'}
                            </span>
                        </td>
                        <td>${user.failedAttempts}</td>
                        <td><fmt:formatDate value="${user.createdAt}" pattern="dd MMM yyyy"/></td>
                        <td class="actions-cell">
                            <c:if test="${user.locked}">
                                <form method="post" action="${pageContext.request.contextPath}/admin/users"
                                      style="display:inline">
                                    <input type="hidden" name="action" value="unlock">
                                    <input type="hidden" name="userId" value="${user.userId}">
                                    <button type="submit" class="btn btn-sm btn-outline">Unlock</button>
                                </form>
                            </c:if>
                            <c:if test="${!user.admin}">
                                <form method="post" action="${pageContext.request.contextPath}/admin/users"
                                      style="display:inline"
                                      onsubmit="return confirm('Delete user ${user.fullName}?')">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="userId" value="${user.userId}">
                                    <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="admin-footer.jsp" %>
