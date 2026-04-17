<%-- Reusable car form fields included in both Add and Edit modals --%>
<div class="form-row">
    <div class="form-group">
        <label>Model Name</label>
        <input type="text" name="modelName" required placeholder="e.g. BYD Seal">
    </div>
    <div class="form-group">
        <label>Category</label>
        <select name="category" required>
            <option value="">-- Select --</option>
            <option value="sedan">Sedan</option>
            <option value="suv">SUV</option>
            <option value="hatchback">Hatchback</option>
            <option value="mpv">MPV</option>
            <option value="sports">Sports</option>
        </select>
    </div>
</div>
<div class="form-row">
    <div class="form-group">
        <label>Year</label>
        <input type="number" name="year" required min="2020" max="2030" value="2024">
    </div>
    <div class="form-group">
        <label>Color</label>
        <input type="text" name="color" required placeholder="e.g. Aurora White">
    </div>
</div>
<div class="form-row">
    <div class="form-group">
        <label>Buy Price ($)</label>
        <input type="number" name="priceBuy" required min="0" step="0.01" placeholder="45000.00">
    </div>
    <div class="form-group">
        <label>Rent Per Day ($)</label>
        <input type="number" name="priceRentPerDay" required min="0" step="0.01" placeholder="85.00">
    </div>
</div>
<div class="form-row">
    <div class="form-group">
        <label>Range (km)</label>
        <input type="number" name="rangeKm" required min="0" placeholder="570">
    </div>
    <div class="form-group">
        <label>Battery (kWh)</label>
        <input type="number" name="batteryKwh" required min="0" step="0.01" placeholder="82.56">
    </div>
</div>
<div class="form-row">
    <div class="form-group">
        <label>Seats</label>
        <input type="number" name="seats" required min="2" max="9" value="5">
    </div>
    <div class="form-group">
        <label>Stock Qty</label>
        <input type="number" name="stockQty" required min="0" value="1">
    </div>
</div>
<div class="form-group">
    <label>Image Filename</label>
    <input type="text" name="imageUrl" placeholder="e.g. seal.jpg">
</div>
<div class="form-group">
    <label>Description</label>
    <textarea name="description" rows="3" placeholder="Short description of the model..."></textarea>
</div>
<div class="form-row">
    <label class="checkbox-label">
        <input type="checkbox" name="availableBuy" checked> Available for Purchase
    </label>
    <label class="checkbox-label">
        <input type="checkbox" name="availableRent" checked> Available for Rent
    </label>
</div>
