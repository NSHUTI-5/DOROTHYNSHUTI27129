package id27129.q4;

public class PurchaseOrder extends Product {
    private String poNumber;
    public PurchaseOrder(int id, String orgName, String contactEmail, String deptName, String deptCode,
                         String supplierName, String supplierTIN, String contact,
                         String productName, double unitPrice, int quantity, String poNumber) {
        super(id, orgName, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity);
        if (poNumber==null || poNumber.isEmpty()) throw new IllegalArgumentException("poNumber required");
        this.poNumber = poNumber;
    }
    public double getTotalAmount(){ return lineTotal(); }
}

