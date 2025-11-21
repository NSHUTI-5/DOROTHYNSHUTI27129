package id27129.q4;

public class Organization extends Entity {
    private String orgName; private String contactEmail;
    public Organization(int id, String orgName, String contactEmail){
        super(id);
        if (contactEmail==null || !contactEmail.contains("@")) throw new IllegalArgumentException("invalid email");
        this.orgName = orgName; this.contactEmail = contactEmail;
    }
}

