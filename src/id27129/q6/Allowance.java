package id27129.q6;

public class Allowance extends Deduction {
    private double overtimeHours; private double overtimeRate; private double bonus;
    public Allowance(int id, String orgName, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, double baseSalary, boolean rssbRegistered, int month, int year, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus){
        super(id, orgName, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, baseSalary, rssbRegistered, month, year, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction);
        if (overtimeHours < 0 || overtimeRate < 0 || bonus < 0) throw new IllegalArgumentException(">=0");
        this.overtimeHours = overtimeHours; this.overtimeRate = overtimeRate; this.bonus = bonus;
    }
    public double overtimeAmount(){ return overtimeHours * overtimeRate; }
}

