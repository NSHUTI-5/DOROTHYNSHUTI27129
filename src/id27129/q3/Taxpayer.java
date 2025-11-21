package id27129.q3;

public class Taxpayer extends TaxCategory {
    private String tin;
    private String taxpayerName;
    public Taxpayer(int id, String name, String region, String email, String categoryName, double rate, String code,
                    String tin, String taxpayerName) {
        super(id, name, region, email, categoryName, rate, code);
        if (tin == null || tin.length() != 9) throw new IllegalArgumentException("TIN must be 9 digits");
        this.tin = tin; this.taxpayerName = taxpayerName;
    }
}

