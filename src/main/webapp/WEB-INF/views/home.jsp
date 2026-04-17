<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<c:set var="pageTitle" value="BYD AutoHub – Electric Vehicles Nepal" />
<%@ include file="header.jsp" %>

<!-- HERO -->
<section class="hero">
    <div class="hero-content">
        <h1>Drive the Future<br><span>with BYD Electric</span></h1>
        <p>Nepal's leading BYD dealership. Buy or rent the world's best-selling electric vehicles.</p>
        <div class="hero-buttons">
            <a href="${pageContext.request.contextPath}/buy"  class="btn btn-primary">Buy a Car</a>
            <a href="${pageContext.request.contextPath}/rent" class="btn btn-outline">Rent a Car</a>
        </div>
    </div>
    <div class="hero-badge">
        <span>100%</span>
        <small>Electric</small>
    </div>
</section>

<!-- STATS BAR -->
<section class="stats-bar">
    <div class="stat"><span>8+</span><small>BYD Models</small></div>
    <div class="stat"><span>570km</span><small>Max Range</small></div>
    <div class="stat"><span>1100hp</span><small>Peak Power</small></div>
    <div class="stat"><span>0%</span><small>Emissions</small></div>
</section>

<!-- FEATURED CARS -->
<section class="section featured-section">
    <div class="section-header">
        <h2>Featured Models</h2>
        <a href="${pageContext.request.contextPath}/cars" class="see-all">View all →</a>
    </div>
    <div class="car-grid">
        <c:forEach var="car" items="${featuredCars}">
            <div class="car-card">
                <div class="car-img-wrap">
                    <img src="${pageContext.request.contextPath}/images/${car.imageUrl}"
                         alt="${car.modelName}"
                         onerror="this.src='${pageContext.request.contextPath}/images/placeholder.jpg'">
                    <span class="car-badge">${car.getCategoryDisplay()}</span>
                </div>
                <div class="car-info">
                    <h3>${car.modelName}</h3>
                    <p class="car-range">&#9889; ${car.rangeKm} km range</p>
                    <div class="car-prices">
                        <span class="price-buy">$<fmt:formatNumber value="${car.priceBuy}" pattern="#,##0"/></span>
                        <span class="price-rent">$<fmt:formatNumber value="${car.priceRentPerDay}" pattern="#,##0"/>/day</span>
                    </div>
                    <div class="car-actions">
                        <a href="${pageContext.request.contextPath}/customer/order?carId=${car.carId}"
                           class="btn btn-sm btn-primary" onclick="requireLogin(event, this.href)">Buy</a>
                        <a href="${pageContext.request.contextPath}/customer/rental?carId=${car.carId}"
                           class="btn btn-sm btn-outline" onclick="requireLogin(event, this.href)">Rent</a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</section>

<!-- WHY BYD -->
<section class="section why-section">
    <h2>Why Choose BYD?</h2>
    <div class="why-grid">
        <div class="why-card">
            <div class="why-icon">&#128267;</div>
            <h3>Blade Battery</h3>
            <p>BYD's proprietary blade battery technology offers superior safety and longer lifespan.</p>
        </div>
        <div class="why-card">
            <div class="why-icon">&#9889;</div>
            <h3>Fast Charging</h3>
            <p>DC fast charging restores 80% battery capacity in under 30 minutes.</p>
        </div>
        <div class="why-card">
            <div class="why-icon">&#127758;</div>
            <h3>Zero Emissions</h3>
            <p>Drive guilt-free with fully electric powertrains and no tailpipe emissions.</p>
        </div>
        <div class="why-card">
            <div class="why-icon">&#128736;</div>
            <h3>Full Warranty</h3>
            <p>8-year / 160,000 km battery warranty for peace of mind ownership.</p>
        </div>
    </div>
</section>

<!-- CTA -->
<section class="cta-section">
    <div class="cta-content">
        <h2>Ready to go electric?</h2>
        <p>Register today and get access to exclusive deals on Nepal's best EV selection.</p>
        <c:if test="${empty sessionScope.loggedUser}">
            <a href="${pageContext.request.contextPath}/register" class="btn btn-primary btn-lg">Get Started</a>
        </c:if>
        <c:if test="${not empty sessionScope.loggedUser}">
            <a href="${pageContext.request.contextPath}/cars" class="btn btn-primary btn-lg">Browse All Models</a>
        </c:if>
    </div>
</section>

<script>
function requireLogin(e, href) {
    <c:if test="${empty sessionScope.loggedUser}">
        e.preventDefault();
        window.location.href = '${pageContext.request.contextPath}/login?redirect=' + encodeURIComponent(href);
    </c:if>
}
</script>

<%@ include file="footer.jsp" %>
