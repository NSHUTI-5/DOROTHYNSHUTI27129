package id27129.q6;

public class Department extends Organization {
    private String deptName; private String deptCode; private String managerName;
    public Department(int id, String orgName, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName){
        super(id, orgName, rssbNumber, contactEmail);
        if (deptCode==null || deptCode.length()<3) throw new IllegalArgumentException("deptCode>=3");
        this.deptName=deptName; this.deptCode=deptCode; this.managerName=managerName;
    }
}

