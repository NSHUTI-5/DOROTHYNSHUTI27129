package id27129.q4;

public class Inspection extends Delivery {
    private String inspectorName;
    private String status; // Passed/Failed
    public Inspection(int id, String orgName, String contactEmail, String deptName, String deptCode,
                      String supplierName, String supplierTIN, String contact,
                      String productName, double unitPrice, int quantity, String poNumber, String deliveredBy,
                      String inspectorName, String status) {
        super(id, orgName, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, deliveredBy);
        if (!"Passed".equalsIgnoreCase(status) && !"Failed".equalsIgnoreCase(status)) throw new IllegalArgumentException("status invalid");
        this.inspectorName = inspectorName; this.status = status;
    }
}
