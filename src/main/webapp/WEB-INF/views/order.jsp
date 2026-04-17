<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<c:set var="pageTitle" value="Buy ${car.modelName} – BYD AutoHub" />
<%@ include file="header.jsp" %>

<section class="checkout-section">
    <div class="checkout-container">
        <h1>Purchase Confirmation</h1>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <div class="checkout-grid">
            <!-- Car Summary -->
            <div class="checkout-car-card">
                <img src="${pageContext.request.contextPath}/images/${car.imageUrl}"
                     alt="${car.modelName}"
                     onerror="this.src='${pageContext.request.contextPath}/images/placeholder.jpg'">
                <div class="checkout-car-info">
                    <h2>${car.modelName}</h2>
                    <p class="car-year">${car.year} &bull; ${car.color}</p>
                    <ul class="spec-list">
                        <li><span>Range</span><strong>${car.rangeKm} km</strong></li>
                        <li><span>Battery</span><strong>${car.batteryKwh} kWh</strong></li>
                        <li><span>Seats</span><strong>${car.seats}</strong></li>
                        <li><span>Category</span><strong>${car.getCategoryDisplay()}</strong></li>
                    </ul>
                    <div class="checkout-total">
                        <span>Purchase Price</span>
                        <strong class="price-big">$<fmt:formatNumber value="${car.priceBuy}" pattern="#,##0.00"/></strong>
                    </div>
                </div>
            </div>

            <!-- Order Form -->
            <div class="checkout-form-card">
                <h3>Order Details</h3>
                <form action="${pageContext.request.contextPath}/customer/order" method="post" class="checkout-form">
                    <input type="hidden" name="carId" value="${car.carId}">

                    <div class="form-group">
                        <label>Buyer Name</label>
                        <input type="text" value="${sessionScope.loggedUser.fullName}" readonly class="input-readonly">
                    </div>

                    <div class="form-group">
                        <label>Email</label>
                        <input type="text" value="${sessionScope.loggedUser.email}" readonly class="input-readonly">
                    </div>

                    <div class="form-group">
                        <label for="paymentMethod">Payment Method</label>
                        <select id="paymentMethod" name="paymentMethod" required>
                            <option value="">-- Select --</option>
                            <option value="Bank Transfer">Bank Transfer</option>
                            <option value="eSewa">eSewa</option>
                            <option value="Khalti">Khalti</option>
                            <option value="Cash on Delivery">Cash on Delivery</option>
                            <option value="Credit Card">Credit Card</option>
                        </select>
                    </div>

                    <div class="form-group">
                        <label for="notes">Notes (optional)</label>
                        <textarea id="notes" name="notes" rows="3"
                                  placeholder="Any special requests or delivery instructions..."></textarea>
                    </div>

                    <div class="order-summary-box">
                        <div class="summary-row">
                            <span>Vehicle Price</span>
                            <span>$<fmt:formatNumber value="${car.priceBuy}" pattern="#,##0.00"/></span>
                        </div>
                        <div class="summary-row summary-total">
                            <span>Total</span>
                            <strong>$<fmt:formatNumber value="${car.priceBuy}" pattern="#,##0.00"/></strong>
                        </div>
                    </div>

                    <div class="checkout-actions">
                        <a href="${pageContext.request.contextPath}/buy" class="btn btn-outline">← Back</a>
                        <button type="submit" class="btn btn-primary">Confirm Purchase</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</section>

<%@ include file="footer.jsp" %>
