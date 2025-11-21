package id27129.q4;

public class Supplier extends Department {
    private String supplierName; private String supplierTIN; private String contact;
    public Supplier(int id, String orgName, String contactEmail, String deptName, String deptCode,
                    String supplierName, String supplierTIN, String contact){
        super(id, orgName, contactEmail, deptName, deptCode);
        if (supplierTIN==null || supplierTIN.length()!=9) throw new IllegalArgumentException("TIN=9");
        if (contact==null || contact.length()!=10) throw new IllegalArgumentException("phone=10");
        this.supplierName=supplierName; this.supplierTIN=supplierTIN; this.contact=contact;
    }
}

