package id27129.q2;

public class Airport extends Entity {
    private String name;
    private String code; // 3 uppercase letters
    public Airport(int id, String name, String code) {
        super(id);
        if (code == null || code.length() != 3) throw new IllegalArgumentException("code must be 3 letters");
        this.name = name; this.code = code;
    }
    public String getName(){return name;}
    public String getCode(){return code;}
}
