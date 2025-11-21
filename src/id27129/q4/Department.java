package id27129.q4;

public class Department extends Organization {
    private String deptName; private String deptCode;
    public Department(int id, String orgName, String contactEmail, String deptName, String deptCode){
        super(id, orgName, contactEmail);
        if (deptCode==null || deptCode.length()<3) throw new IllegalArgumentException("deptCode>=3");
        this.deptName = deptName; this.deptCode = deptCode;
    }
}

