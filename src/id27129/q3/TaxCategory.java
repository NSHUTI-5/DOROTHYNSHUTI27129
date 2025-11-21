package id27129.q3;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;
    public TaxCategory(int id, String name, String region, String email, String categoryName, double rate, String code) {
        super(id, name, region, email);
        if (rate <= 0) throw new IllegalArgumentException("rate>0");
        if (code == null || code.length() < 3) throw new IllegalArgumentException("code>=3");
        this.categoryName = categoryName; this.rate = rate; this.code = code;
    }
    public double getRate(){return rate;}
}

