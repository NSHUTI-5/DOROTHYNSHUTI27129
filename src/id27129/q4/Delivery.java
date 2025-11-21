package id27129.q4;

public class Delivery extends PurchaseOrder {
    private String deliveredBy;
    public Delivery(int id, String orgName, String contactEmail, String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact,
                    String productName, double unitPrice, int quantity, String poNumber, String deliveredBy) {
        super(id, orgName, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber);
        if (deliveredBy==null || deliveredBy.isEmpty()) throw new IllegalArgumentException("deliveredBy required");
        this.deliveredBy = deliveredBy;
    }
}

