package id27129.q6;

public class Employee extends Department {
    private int employeeID; private String fullName; private double baseSalary; private boolean rssbRegistered;
    public Employee(int id, String orgName, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, double baseSalary, boolean rssbRegistered){
        super(id, orgName, rssbNumber, contactEmail, deptName, deptCode, managerName);
        if (employeeID < 1000) throw new IllegalArgumentException("employeeID>=1000");
        if (baseSalary <= 0) throw new IllegalArgumentException("baseSalary>0");
        this.employeeID=employeeID; this.fullName=fullName; this.baseSalary=baseSalary; this.rssbRegistered=rssbRegistered;
    }
    public double getBaseSalary(){return baseSalary;}
    public String getFullName(){return fullName;}
}
