package id27129.q1;

public class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone;

    public Supplier(int id, String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {

        super(id, warehouseName, location, contactNumber, categoryName, categoryCode);

        if (supplierEmail == null || !supplierEmail.contains("@"))
            throw new IllegalArgumentException("invalid email");

        if (supplierPhone == null || supplierPhone.length() != 10)
            throw new IllegalArgumentException("phone must be 10 digits");

        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.supplierPhone = supplierPhone;
    }
}

