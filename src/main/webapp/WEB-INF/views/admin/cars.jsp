<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"  %>
<c:set var="pageTitle" value="Manage Cars" />
<%@ include file="admin-header.jsp" %>

<c:if test="${not empty param.success}">
    <div class="alert alert-success">Car saved successfully.</div>
</c:if>

<div class="admin-card">
    <div class="admin-card-header">
        <h2>All Cars</h2>
        <button class="btn btn-primary" onclick="openModal('addCarModal')">+ Add Car</button>
    </div>
    <div class="table-responsive">
        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th><th>Model</th><th>Category</th><th>Year</th>
                    <th>Buy Price</th><th>Rent/Day</th><th>Range</th>
                    <th>Stock</th><th>Buy</th><th>Rent</th><th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="car" items="${cars}">
                    <tr>
                        <td>${car.carId}</td>
                        <td><strong>${car.modelName}</strong></td>
                        <td>${car.getCategoryDisplay()}</td>
                        <td>${car.year}</td>
                        <td>$<fmt:formatNumber value="${car.priceBuy}" pattern="#,##0"/></td>
                        <td>$<fmt:formatNumber value="${car.priceRentPerDay}" pattern="#,##0"/></td>
                        <td>${car.rangeKm} km</td>
                        <td>${car.stockQty}</td>
                        <td><span class="status-badge ${car.availableBuy ? 'status-confirmed' : 'status-cancelled'}">${car.availableBuy ? 'Yes' : 'No'}</span></td>
                        <td><span class="status-badge ${car.availableRent ? 'status-confirmed' : 'status-cancelled'}">${car.availableRent ? 'Yes' : 'No'}</span></td>
                        <td class="actions-cell">
                            <button class="btn btn-sm btn-outline"
                                onclick="openEditCar(${car.carId},'${car.modelName}','${car.category}',
                                    ${car.year},'${car.color}',${car.priceBuy},${car.priceRentPerDay},
                                    ${car.rangeKm},${car.batteryKwh},${car.seats},
                                    '${car.imageUrl}',${car.availableBuy},${car.availableRent},${car.stockQty},
                                    `${car.description}`)">Edit</button>
                            <form method="post" action="${pageContext.request.contextPath}/admin/cars"
                                  style="display:inline"
                                  onsubmit="return confirm('Delete ${car.modelName}?')">
                                <input type="hidden" name="action"  value="delete">
                                <input type="hidden" name="carId"   value="${car.carId}">
                                <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<!-- ADD CAR MODAL -->
<div class="modal-overlay" id="addCarModal">
    <div class="modal">
        <div class="modal-header">
            <h3>Add New Car</h3>
            <button class="modal-close" onclick="closeModal('addCarModal')">&#10005;</button>
        </div>
        <form method="post" action="${pageContext.request.contextPath}/admin/cars" class="modal-form">
            <input type="hidden" name="action" value="add">
            <%@ include file="car-form-fields.jsp" %>
            <div class="modal-footer">
                <button type="button" class="btn btn-outline" onclick="closeModal('addCarModal')">Cancel</button>
                <button type="submit" class="btn btn-primary">Add Car</button>
            </div>
        </form>
    </div>
</div>

<!-- EDIT CAR MODAL -->
<div class="modal-overlay" id="editCarModal">
    <div class="modal">
        <div class="modal-header">
            <h3>Edit Car</h3>
            <button class="modal-close" onclick="closeModal('editCarModal')">&#10005;</button>
        </div>
        <form method="post" action="${pageContext.request.contextPath}/admin/cars" class="modal-form" id="editCarForm">
            <input type="hidden" name="action" value="edit">
            <input type="hidden" name="carId"  id="editCarId">
            <%@ include file="car-form-fields.jsp" %>
            <div class="modal-footer">
                <button type="button" class="btn btn-outline" onclick="closeModal('editCarModal')">Cancel</button>
                <button type="submit" class="btn btn-primary">Save Changes</button>
            </div>
        </form>
    </div>
</div>

<script>
function openModal(id)  { document.getElementById(id).classList.add('active'); }
function closeModal(id) { document.getElementById(id).classList.remove('active'); }

function openEditCar(id, model, cat, year, color, priceBuy, priceRent,
                     range, battery, seats, img, avBuy, avRent, stock, desc) {
    const f = document.getElementById('editCarForm');
    document.getElementById('editCarId').value    = id;
    f.querySelector('[name=modelName]').value      = model;
    f.querySelector('[name=category]').value       = cat;
    f.querySelector('[name=year]').value           = year;
    f.querySelector('[name=color]').value          = color;
    f.querySelector('[name=priceBuy]').value       = priceBuy;
    f.querySelector('[name=priceRentPerDay]').value = priceRent;
    f.querySelector('[name=rangeKm]').value        = range;
    f.querySelector('[name=batteryKwh]').value     = battery;
    f.querySelector('[name=seats]').value          = seats;
    f.querySelector('[name=imageUrl]').value       = img;
    f.querySelector('[name=stockQty]').value       = stock;
    f.querySelector('[name=description]').value    = desc;
    f.querySelector('[name=availableBuy]').checked  = avBuy;
    f.querySelector('[name=availableRent]').checked = avRent;
    openModal('editCarModal');
}
</script>

<%@ include file="admin-footer.jsp" %>
