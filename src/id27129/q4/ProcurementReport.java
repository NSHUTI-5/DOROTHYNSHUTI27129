package id27129.q4;

import java.util.Scanner;

public final class ProcurementReport extends Invoice {
    private String reportDate;
    private String summary;

    public ProcurementReport(int id, String orgName, String contactEmail, String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity, String poNumber, String deliveredBy,
                             String inspectorName, String status, String invoiceNo, double invoiceAmount,
                             String reportDate, String summary) {
        super(id, orgName, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, deliveredBy, inspectorName, status, invoiceNo, invoiceAmount);
        this.reportDate = reportDate; this.summary = summary;
    }

    public double calculateTotal() { return getInvoiceAmount(); }

    public void printReport() {
        System.out.println("=== Procurement Report 27129 ===");
        System.out.println("Report Date: " + reportDate + " 27129");
        System.out.println("Invoice Amount: " + calculateTotal() + " 27129");
        System.out.println("Summary: " + summary + " 27129");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Supplier name: ");
            String s = sc.nextLine();
            System.out.print("Product name: ");
            String p = sc.nextLine();
            System.out.print("Invoice amount: ");
            double ia = Double.parseDouble(sc.nextLine());
            ProcurementReport pr = new ProcurementReport(1, "Org", "org@ex.com", "Dept", "D01", s, "123456789", "0780000000", p, 10.0, 1, "PO1", "Driver", "Inspector", "Passed", "INV-1", ia, "2025-11-19", "All good");
            pr.printReport();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " 27129");
        } finally {
            sc.close();
        }
    }
}

