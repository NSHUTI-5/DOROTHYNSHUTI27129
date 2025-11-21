package id27129.q4;

public class Invoice extends Inspection {
    private String invoiceNo;
    private double invoiceAmount;
    public Invoice(int id, String orgName, String contactEmail, String deptName, String deptCode,
                   String supplierName, String supplierTIN, String contact,
                   String productName, double unitPrice, int quantity, String poNumber, String deliveredBy,
                   String inspectorName, String status, String invoiceNo, double invoiceAmount) {
        super(id, orgName, contactEmail, deptName, deptCode, supplierName, supplierTIN, contact, productName, unitPrice, quantity, poNumber, deliveredBy, inspectorName, status);
        if (invoiceAmount <= 0) throw new IllegalArgumentException("amount>0");
        this.invoiceNo = invoiceNo; this.invoiceAmount = invoiceAmount;
    }
    public double getInvoiceAmount(){return invoiceAmount;}
}

