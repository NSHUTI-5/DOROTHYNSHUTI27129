package id27129.q6;

public class Organization extends Entity {
    private String orgName; private String rssbNumber; private String contactEmail;
    public Organization(int id, String orgName, String rssbNumber, String contactEmail){
        super(id);
        if (rssbNumber==null || rssbNumber.length()!=8) throw new IllegalArgumentException("rssbNumber=8 digits");
        if (contactEmail==null || !contactEmail.contains("@")) throw new IllegalArgumentException("invalid email");
        this.orgName=orgName; this.rssbNumber=rssbNumber; this.contactEmail=contactEmail;
    }
}

