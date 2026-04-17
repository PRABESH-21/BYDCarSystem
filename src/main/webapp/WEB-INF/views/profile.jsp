<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<c:set var="pageTitle" value="My Account – BYD AutoHub" />
<%@ include file="header.jsp" %>

<section class="dashboard-section">
    <div class="dashboard-container">

        <aside class="dashboard-sidebar">
            <div class="sidebar-avatar">
                <div class="avatar-circle"></div>
                <h3>${sessionScope.loggedUser.fullName}</h3>
                <p>${sessionScope.loggedUser.email}</p>
            </div>
            <nav class="sidebar-nav">
                <a href="#profile"  class="sidebar-link active" data-tab="profile">&#128100; Profile</a>
                <a href="#orders"   class="sidebar-link"        data-tab="orders">&#128666; My Purchases</a>
                <a href="#rentals"  class="sidebar-link"        data-tab="rentals">&#128663; My Rentals</a>
                <a href="${pageContext.request.contextPath}/logout" class="sidebar-link sidebar-logout">&#128682; Logout</a>
            </nav>
        </aside>

        <div class="dashboard-main">

            <!-- Alerts -->
            <c:if test="${not empty error}">
                <div class="alert alert-error">${error}</div>
            </c:if>
            <c:if test="${not empty success}">
                <div class="alert alert-success">${success}</div>
            </c:if>
            <c:if test="${param.success eq 'ordered'}">
                <div class="alert alert-success">Purchase order placed successfully!</div>
            </c:if>
            <c:if test="${param.success eq 'booked'}">
                <div class="alert alert-success">Rental booked successfully!</div>
            </c:if>

            <!-- PROFILE TAB -->
            <div class="tab-content active" id="tab-profile">
                <h2>Edit Profile</h2>
                <form action="${pageContext.request.contextPath}/customer/profile"
                      method="post" class="profile-form">

                    <div class="form-group">
                        <label>Full Name</label>
                        <input type="text" name="fullName" required
                               value="${profileUser.fullName}"
                               pattern="[A-Za-z ]{2,100}">
                    </div>
                    <div class="form-group">
                        <label>Email (read-only)</label>
                        <input type="email" value="${profileUser.email}" readonly class="input-readonly">
                    </div>
                    <div class="form-group">
                        <label>Phone</label>
                        <input type="tel" name="phone" required
                               value="${profileUser.phone}"
                               pattern="[0-9]{7,15}">
                    </div>

                    <hr class="divider">
                    <h3>Change Password <small>(leave blank to keep current)</small></h3>

                    <div class="form-group">
                        <label>Current Password</label>
                        <input type="password" name="currentPassword" placeholder="Enter current password">
                    </div>
                    <div class="form-group">
                        <label>New Password</label>
                        <input type="password" name="newPassword" placeholder="Min 8 chars, uppercase, digit, special">
                    </div>
                    <div class="form-group">
                        <label>Confirm New Password</label>
                        <input type="password" name="confirmPassword" placeholder="Repeat new password">
                    </div>

                    <button type="submit" class="btn btn-primary">Save Changes</button>
                </form>
            </div>

            <!-- PURCHASES TAB -->
            <div class="tab-content" id="tab-orders">
                <h2>My Purchases</h2>
                <c:choose>
                    <c:when test="${empty purchaseOrders}">
                        <div class="empty-state">
                            <p>You haven't purchased any cars yet.</p>
                            <a href="${pageContext.request.contextPath}/buy" class="btn btn-primary">Browse Cars</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive">
                            <table class="data-table">
                                <thead>
                                    <tr>
                                        <th>Order #</th>
                                        <th>Model</th>
                                        <th>Amount</th>
                                        <th>Payment</th>
                                        <th>Date</th>
                                        <th>Status</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="order" items="${purchaseOrders}">
                                        <tr>
                                            <td>#${order.orderId}</td>
                                            <td>${order.carModelName}</td>
                                            <td>$<fmt:formatNumber value="${order.totalAmount}" pattern="#,##0.00"/></td>
                                            <td>${order.paymentMethod}</td>
                                            <td><fmt:formatDate value="${order.orderDate}" pattern="dd MMM yyyy"/></td>
                                            <td><span class="status-badge status-${order.status}">${order.status}</span></td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

            <!-- RENTALS TAB -->
            <div class="tab-content" id="tab-rentals">
                <h2>My Rentals</h2>
                <c:choose>
                    <c:when test="${empty rentalOrders}">
                        <div class="empty-state">
                            <p>You haven't rented any cars yet.</p>
                            <a href="${pageContext.request.contextPath}/rent" class="btn btn-primary">Browse Rentals</a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <div class="table-responsive">
                            <table class="data-table">
                                <thead>
                                    <tr>
                                        <th>Rental #</th>
                                        <th>Model</th>
                                        <th>Start</th>
                                        <th>End</th>
                                        <th>Days</th>
                                        <th>Total</th>
                                        <th>Status</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="rental" items="${rentalOrders}">
                                        <tr>
                                            <td>#${rental.rentalId}</td>
                                            <td>${rental.carModelName}</td>
                                            <td><fmt:formatDate value="${rental.startDate}" pattern="dd MMM yyyy"/></td>
                                            <td><fmt:formatDate value="${rental.endDate}"   pattern="dd MMM yyyy"/></td>
                                            <td>${rental.totalDays}</td>
                                            <td>$<fmt:formatNumber value="${rental.totalAmount}" pattern="#,##0.00"/></td>
                                            <td><span class="status-badge status-${rental.status}">${rental.status}</span></td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

        </div><!-- end dashboard-main -->
    </div><!-- end dashboard-container -->
</section>

<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>

<script>
// Tab switching
const links = document.querySelectorAll('.sidebar-link[data-tab]');
const tabs  = document.querySelectorAll('.tab-content');

function showTab(tabId) {
    tabs.forEach(t  => t.classList.remove('active'));
    links.forEach(l => l.classList.remove('active'));
    const tab  = document.getElementById('tab-' + tabId);
    const link = document.querySelector('[data-tab="' + tabId + '"]');
    if (tab)  tab.classList.add('active');
    if (link) link.classList.add('active');
}

links.forEach(link => {
    link.addEventListener('click', function(e) {
        e.preventDefault();
        showTab(this.dataset.tab);
    });
});

// Open correct tab on load (from URL param or success redirect)
const urlTab = new URLSearchParams(window.location.search).get('tab');
if (urlTab) showTab(urlTab);
</script>

<%@ include file="footer.jsp" %>
