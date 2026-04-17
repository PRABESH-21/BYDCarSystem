<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<%@ taglib prefix="fn"  uri="jakarta.tags.functions" %>
<c:set var="pageTitle" value="${pageTitle} – BYD AutoHub" />
<%@ include file="header.jsp" %>

<section class="cars-section">
    <div class="cars-header">
        <h1>${pageTitle}</h1>
        <div class="cars-filter" id="filterBar">
            <button class="filter-btn active" data-filter="all">All</button>
            <button class="filter-btn" data-filter="sedan">Sedan</button>
            <button class="filter-btn" data-filter="suv">SUV</button>
            <button class="filter-btn" data-filter="hatchback">Hatchback</button>
        </div>
    </div>

    <c:if test="${not empty error}">
        <div class="alert alert-error">${error}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty cars}">
            <div class="empty-state">
                <p>No cars available at the moment. Please check back soon.</p>
            </div>
        </c:when>
        <c:otherwise>
            <div class="car-grid" id="carGrid">
                <c:forEach var="car" items="${cars}">
                    <div class="car-card" data-category="${car.category}">
                        <div class="car-img-wrap">
                            <img src="${pageContext.request.contextPath}/images/${car.imageUrl}"
                                 alt="${car.modelName}"
                                 onerror="this.src='${pageContext.request.contextPath}/images/placeholder.jpg'">
                            <span class="car-badge">${car.getCategoryDisplay()}</span>
                            <c:if test="${mode eq 'buy' && car.stockQty le 2}">
                                <span class="car-badge badge-urgent">Only ${car.stockQty} left!</span>
                            </c:if>
                        </div>
                        <div class="car-info">
                            <h3>${car.modelName}</h3>
                            <div class="car-specs">
                                <span title="Range">&#9889; ${car.rangeKm} km</span>
                                <span title="Seats">&#128101; ${car.seats} seats</span>
                                <span title="Battery">&#128267; ${car.batteryKwh} kWh</span>
                            </div>
                            <p class="car-desc"></p>
                            <div class="car-prices">
                                <c:if test="${mode ne 'rent'}">
                                    <span class="price-buy">
                                        $<fmt:formatNumber value="${car.priceBuy}" pattern="#,##0"/>
                                    </span>
                                </c:if>
                                <c:if test="${mode ne 'buy'}">
                                    <span class="price-rent">
                                        $<fmt:formatNumber value="${car.priceRentPerDay}" pattern="#,##0"/>/day
                                    </span>
                                </c:if>
                            </div>
                            <div class="car-actions">
                                <c:if test="${mode ne 'rent'}">
                                    <c:choose>
                                        <c:when test="${car.availableBuy}">
                                            <a href="${pageContext.request.contextPath}/customer/order?carId=${car.carId}"
                                               class="btn btn-sm btn-primary"
                                               onclick="requireLogin(event, this.href)">Buy Now</a>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="btn btn-sm btn-disabled">Sold Out</span>
                                        </c:otherwise>
                                    </c:choose>
                                </c:if>
                                <c:if test="${mode ne 'buy'}">
                                    <c:choose>
                                        <c:when test="${car.availableRent}">
                                            <a href="${pageContext.request.contextPath}/customer/rental?carId=${car.carId}"
                                               class="btn btn-sm btn-outline"
                                               onclick="requireLogin(event, this.href)">Rent</a>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="btn btn-sm btn-disabled">Unavailable</span>
                                        </c:otherwise>
                                    </c:choose>
                                </c:if>
                                <c:if test="${mode eq 'all'}">
                                    <c:if test="${car.availableBuy}">
                                        <a href="${pageContext.request.contextPath}/customer/order?carId=${car.carId}"
                                           class="btn btn-sm btn-primary"
                                           onclick="requireLogin(event, this.href)">Buy</a>
                                    </c:if>
                                    <c:if test="${car.availableRent}">
                                        <a href="${pageContext.request.contextPath}/customer/rental?carId=${car.carId}"
                                           class="btn btn-sm btn-outline"
                                           onclick="requireLogin(event, this.href)">Rent</a>
                                    </c:if>
                                </c:if>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:otherwise>
    </c:choose>
</section>

<script>
function requireLogin(e, href) {
    <c:if test="${empty sessionScope.loggedUser}">
        e.preventDefault();
        window.location.href = '${pageContext.request.contextPath}/login?redirect=' + encodeURIComponent(href);
    </c:if>
}

// Category filter
document.querySelectorAll('.filter-btn').forEach(btn => {
    btn.addEventListener('click', function() {
        document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));
        this.classList.add('active');
        const filter = this.dataset.filter;
        document.querySelectorAll('.car-card').forEach(card => {
            card.style.display = (filter === 'all' || card.dataset.category === filter) ? '' : 'none';
        });
    });
});
</script>

<%@ include file="footer.jsp" %>
