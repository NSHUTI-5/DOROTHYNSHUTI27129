package id27129.q6;

public class PayrollPeriod extends Employee {
    private int month; private int year;
    public PayrollPeriod(int id, String orgName, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, double baseSalary, boolean rssbRegistered, int month, int year){
        super(id, orgName, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, baseSalary, rssbRegistered);
        if (month < 1 || month > 12) throw new IllegalArgumentException("month invalid");
        if (year < 2000) throw new IllegalArgumentException("year invalid");
        this.month = month; this.year = year;
    }
}

