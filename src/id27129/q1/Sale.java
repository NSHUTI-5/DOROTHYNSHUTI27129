package id27129.q1;

public class Sale extends Purchase {
    private int soldQuantity;

    public Sale(int id, String warehouseName, String location, String contactNumber,
                String categoryName, String categoryCode,
                String supplierName, String supplierEmail, String supplierPhone,
                String productName, double unitPrice, int stockLimit,
                int quantityAvailable, int reorderLevel,
                int purchasedQuantity, int soldQuantity) {

        super(id, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel,
                purchasedQuantity);

        if (soldQuantity <= 0)
            throw new IllegalArgumentException("sold qty > 0");

        this.soldQuantity = soldQuantity;
    }
}
