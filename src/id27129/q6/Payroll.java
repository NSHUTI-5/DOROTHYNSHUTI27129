package id27129.q6;

public class Payroll extends Allowance {
    private double grossSalary; private double totalDeductions; private double netSalary;
    public Payroll(int id, String orgName, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, double baseSalary, boolean rssbRegistered, int month, int year, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus){
        super(id, orgName, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, baseSalary, rssbRegistered, month, year, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);
        this.grossSalary = basicPay + totalAllowances() + overtimeAmount() + bonus;
        this.totalDeductions = rssbContribution + payeTax + loanDeduction; // rssbContribution inherited field referenced conceptually
        // To avoid direct access of parent private fields, recompute rssb as 5% below in Payslip when needed
        this.netSalary = grossSalary - totalDeductions;
    }
    public double getGrossSalary(){return grossSalary;}
    public double getNetSalary(){return netSalary;}
}

