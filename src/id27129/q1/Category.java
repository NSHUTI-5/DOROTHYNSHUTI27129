package id27129.q1;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, String warehouseName, String location, String contactNumber,
                    String categoryName, String categoryCode) {
        super(id, warehouseName, location, contactNumber);

        if (categoryCode == null || categoryCode.length() < 3)
            throw new IllegalArgumentException("code must be >= 3 chars");

        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }
}

