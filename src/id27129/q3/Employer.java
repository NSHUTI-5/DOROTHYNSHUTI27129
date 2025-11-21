package id27129.q3;

public class Employer extends Taxpayer {
    private String employerName;
    private String employerTIN;
    private String contact;
    public Employer(int id, String name, String region, String email, String categoryName, double rate, String code,
                    String tin, String taxpayerName, String employerName, String employerTIN, String contact) {
        super(id, name, region, email, categoryName, rate, code, tin, taxpayerName);
        if (employerTIN == null || employerTIN.length() != 9) throw new IllegalArgumentException("employerTIN invalid");
        if (contact == null || contact.length() != 10) throw new IllegalArgumentException("phone must be 10 digits");
        this.employerName = employerName; this.employerTIN = employerTIN; this.contact = contact;
    }
}
