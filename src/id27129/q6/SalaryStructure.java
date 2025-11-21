package id27129.q6;

public class SalaryStructure extends PayrollPeriod {
    private double basicPay; private double transportAllowance; private double housingAllowance;
    public SalaryStructure(int id, String orgName, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, double baseSalary, boolean rssbRegistered, int month, int year, double basicPay, double transportAllowance, double housingAllowance){
        super(id, orgName, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, baseSalary, rssbRegistered, month, year);
        if (basicPay < 0 || transportAllowance < 0 || housingAllowance < 0) throw new IllegalArgumentException(">=0");
        this.basicPay = basicPay; this.transportAllowance = transportAllowance; this.housingAllowance = housingAllowance;
    }
    public double totalAllowances(){ return transportAllowance + housingAllowance; }
}

