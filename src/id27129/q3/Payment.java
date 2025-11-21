package id27129.q3;

public class Payment extends TaxAssessment {
    private double paymentAmount;
    public Payment(int id, String name, String region, String email, String categoryName, double rate, String code,
                   String tin, String taxpayerName, String employerName, String employerTIN, String contact,
                   String employeeName, double salary, String declarationMonth, double totalIncome,
                   double assessedTax, double paymentAmount) {
        super(id, name, region, email, categoryName, rate, code, tin, taxpayerName, employerName, employerTIN, contact, employeeName, salary, declarationMonth, totalIncome, assessedTax);
        if (paymentAmount <= 0) throw new IllegalArgumentException("paymentAmount>0");
        this.paymentAmount = paymentAmount;
    }
    public double getPaymentAmount(){return paymentAmount;}
}

