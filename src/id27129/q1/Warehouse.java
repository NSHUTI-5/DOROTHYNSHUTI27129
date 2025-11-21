package id27129.q1;

public class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber;

    public Warehouse(int id, String warehouseName, String location, String contactNumber) {
        super(id);
        if (contactNumber == null || contactNumber.length() != 10)
            throw new IllegalArgumentException("phone must be 10 digits");

        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }
}

