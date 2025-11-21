package id27129.q3;

public class TaxAuthority extends Entity {
    private String name;
    private String region;
    private String email;
    public TaxAuthority(int id, String name, String region, String email) {
        super(id);
        if (email == null || !email.contains("@")) throw new IllegalArgumentException("invalid email");
        this.name = name; this.region = region; this.email = email;
    }
}

