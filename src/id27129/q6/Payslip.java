package id27129.q6;

import java.util.Scanner;

public final class Payslip extends Payroll {
    private String payslipNumber;
    public Payslip(int id, String orgName, String rssbNumber, String contactEmail, String deptName, String deptCode, String managerName, int employeeID, String fullName, double baseSalary, boolean rssbRegistered, int month, int year, double basicPay, double transportAllowance, double housingAllowance, double rssbContribution, double payeTax, double loanDeduction, double overtimeHours, double overtimeRate, double bonus, String payslipNumber){
        super(id, orgName, rssbNumber, contactEmail, deptName, deptCode, managerName, employeeID, fullName, baseSalary, rssbRegistered, month, year, basicPay, transportAllowance, housingAllowance, rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);
        this.payslipNumber = payslipNumber;
    }

    public void generatePayslip() {
        System.out.println("=== Payslip 27129 ===");
        System.out.println("Payslip No: " + payslipNumber + " 27129");
        System.out.printf("Gross Salary: %.2f 27129%n", getGrossSalary());
        System.out.printf("Net Salary: %.2f 27129%n", getNetSalary());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Employee name: ");
            String en = sc.nextLine();
            System.out.print("Employee ID (>=1000): ");
            int eid = Integer.parseInt(sc.nextLine());
            System.out.print("Basic pay: ");
            double basic = Double.parseDouble(sc.nextLine());
            System.out.print("Transport allowance: ");
            double ta = Double.parseDouble(sc.nextLine());
            System.out.print("Housing allowance: ");
            double ha = Double.parseDouble(sc.nextLine());
            double rssb = 0.05 * basic;
            System.out.print("PAYE amount: ");
            double paye = Double.parseDouble(sc.nextLine());
            System.out.print("Loan deduction: ");
            double loan = Double.parseDouble(sc.nextLine());
            System.out.print("Overtime hours: ");
            double oh = Double.parseDouble(sc.nextLine());
            System.out.print("Overtime rate: ");
            double orate = Double.parseDouble(sc.nextLine());
            System.out.print("Bonus: ");
            double bonus = Double.parseDouble(sc.nextLine());

            Payslip ps = new Payslip(1, "MyOrg", "12345678", "org@ex.com", "HR", "HR1", "Manager", eid, en, basic, true, 11, 2025, basic, ta, ha, rssb, paye, loan, oh, orate, bonus, "PS-001");
            ps.generatePayslip();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " 27129");
        } finally {
            sc.close();
        }
    }
}

