package id27129.q1;

public class Purchase extends StockItem {
    private int purchasedQuantity;

    public Purchase(int id, String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone,
                    String productName, double unitPrice, int stockLimit,
                    int quantityAvailable, int reorderLevel,
                    int purchasedQuantity) {

        super(id, warehouseName, location, contactNumber, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel);

        if (purchasedQuantity <= 0)
            throw new IllegalArgumentException("quantity > 0");

        this.purchasedQuantity = purchasedQuantity;
    }
}
