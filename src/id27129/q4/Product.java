package id27129.q4;

public class Product extends Supplier {
    private String productName; private double unitPrice; private int quantity;
    public Product(int id, String orgName, String contactEmail, String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity) {
        super(id, orgName, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact);
        if (unitPrice <= 0) throw new IllegalArgumentException("unitPrice>0");
        if (quantity < 0) throw new IllegalArgumentException("quantity>=0");
        this.productName = productName; this.unitPrice = unitPrice; this.quantity = quantity;
    }
    public double lineTotal(){ return unitPrice * quantity; }
}

