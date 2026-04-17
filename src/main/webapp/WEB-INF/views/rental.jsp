<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<c:set var="pageTitle" value="Rent ${car.modelName} – BYD AutoHub" />
<%@ include file="header.jsp" %>

<section class="checkout-section">
    <div class="checkout-container">
        <h1>Rental Booking</h1>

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
                        <span>Daily Rate</span>
                        <strong class="price-big">$<fmt:formatNumber value="${car.priceRentPerDay}" pattern="#,##0.00"/>/day</strong>
                    </div>
                </div>
            </div>

            <!-- Rental Form -->
            <div class="checkout-form-card">
                <h3>Booking Details</h3>
                <form action="${pageContext.request.contextPath}/customer/rental" method="post"
                      class="checkout-form" id="rentalForm">
                    <input type="hidden" name="carId" value="${car.carId}">

                    <div class="form-group">
                        <label>Renter Name</label>
                        <input type="text" value="${sessionScope.loggedUser.fullName}" readonly class="input-readonly">
                    </div>

                    <div class="form-row">
                        <div class="form-group">
                            <label for="startDate">Start Date</label>
                            <input type="date" id="startDate" name="startDate" required
                                   value="${not empty startDate ? startDate : ''}"
                                   min="${pageContext.request.attribute['today']}">
                        </div>
                        <div class="form-group">
                            <label for="endDate">End Date</label>
                            <input type="date" id="endDate" name="endDate" required
                                   value="${not empty endDate ? endDate : ''}">
                        </div>
                    </div>

                    <!-- Live cost calculator -->
                    <div class="order-summary-box" id="costSummary" style="display:none">
                        <div class="summary-row">
                            <span id="daysLabel">Days</span>
                            <span id="daysValue">–</span>
                        </div>
                        <div class="summary-row">
                            <span>Daily Rate</span>
                            <span>$<fmt:formatNumber value="${car.priceRentPerDay}" pattern="#,##0.00"/></span>
                        </div>
                        <div class="summary-row summary-total">
                            <span>Estimated Total</span>
                            <strong id="totalCost">–</strong>
                        </div>
                    </div>

                    <div class="checkout-actions">
                        <a href="${pageContext.request.contextPath}/rent" class="btn btn-outline">← Back</a>
                        <button type="submit" class="btn btn-primary">Confirm Booking</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</section>

<script>
// Set minimum start date to today
const todayStr = new Date().toISOString().split('T')[0];
document.getElementById('startDate').min = todayStr;

const ratePerDay = ${car.priceRentPerDay};

function calcCost() {
    const s = document.getElementById('startDate').value;
    const e = document.getElementById('endDate').value;
    if (!s || !e) return;
    const start = new Date(s), end = new Date(e);
    const days = Math.round((end - start) / (1000 * 60 * 60 * 24));
    if (days < 1) {
        document.getElementById('costSummary').style.display = 'none';
        return;
    }
    const total = (days * ratePerDay).toFixed(2);
    document.getElementById('daysLabel').textContent = days + ' day(s)';
    document.getElementById('daysValue').textContent = days;
    document.getElementById('totalCost').textContent = '$' + parseFloat(total).toLocaleString('en-US', {minimumFractionDigits: 2});
    document.getElementById('costSummary').style.display = '';
}

document.getElementById('startDate').addEventListener('change', function() {
    document.getElementById('endDate').min = this.value;
    calcCost();
});
document.getElementById('endDate').addEventListener('change', calcCost);
</script>

<%@ include file="footer.jsp" %>
