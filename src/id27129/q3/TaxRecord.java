package id27129.q3;

import java.util.Scanner;

public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;

    public TaxRecord(int id, String name, String region, String email, String categoryName, double rate, String code,
                     String tin, String taxpayerName, String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String declarationMonth, double totalIncome,
                     double assessedTax, double paymentAmount, String receiptNo) {
        super(id, name, region, email, categoryName, rate, code, tin, taxpayerName, employerName, employerTIN, contact, employeeName, salary, declarationMonth, totalIncome, assessedTax, paymentAmount);
        this.receiptNo = receiptNo;
    }

    public double computeTax() {
        this.totalTax = super.getAssessedTax(); // simplified
        return totalTax;
    }

    public void printRecord() {
        System.out.println("=== Tax Record 27129 ===");
        System.out.println("Receipt: " + receiptNo + " 27129");
        System.out.printf("Total Tax: %.2f 27129%n", totalTax);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("TIN (9 digits): ");
            String tin = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Salary: ");
            double salary = Double.parseDouble(sc.nextLine());
            System.out.print("Assessed tax: ");
            double assessed = Double.parseDouble(sc.nextLine());
            System.out.print("Payment amount: ");
            double paid = Double.parseDouble(sc.nextLine());
            TaxRecord tr = new TaxRecord(1, "RRA", "Region", "rra@tax.org", "Income", 0.18, "INC",
                    tin, name, "Employer", "123456789", "0780000000",
                    name, salary, "2025-11", salary, assessed, paid, "RCPT-001");
            tr.computeTax();
            tr.printRecord();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " 27129");
        } finally {
            sc.close();
        }
    }
}

