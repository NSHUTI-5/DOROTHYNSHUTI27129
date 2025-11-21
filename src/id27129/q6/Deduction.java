package id27129.q6;

public class Deduction extends SalaryStructure {
    private double rssbContribution; private double payeTax; private double loanDeduction;
    public Deduction(int id, String orgName, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, double baseSalary, boolean rssbRegistered, int month, int year, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction){
        super(id, orgName, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, baseSalary, rssbRegistered, month, year, basicPay, transportAllowance, housingAllowance);
        if (rssbContribution < 0 || payeTax < 0 || loanDeduction < 0) throw new IllegalArgumentException(">=0");
        this.rssbContribution = rssbContribution; this.payeTax = payeTax; this.loanDeduction = loanDeduction;
    }
    public double totalDeductions(){ return rssbContribution + payeTax + loanDeduction; }
}

