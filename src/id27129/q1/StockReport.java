package id27129.q1;

public final class StockReport extends Inventory {
    private String reportDate;
    private String remarks;

    public StockReport(int id, String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       int purchasedQuantity, int soldQuantity,
                       int totalItems, double stockValue,
                       String reportDate, String remarks) {

        super(id, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel,
                purchasedQuantity, soldQuantity,
                totalItems, stockValue);

        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public String generateReport() {
        return "STOCK REPORT GENERATED - ID27129";
    }
}

