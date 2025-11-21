package id27129.q3;

public class TaxAssessment extends TaxDeclaration {
    private double assessedTax;
    public TaxAssessment(int id, String name, String region, String email, String categoryName, double rate, String code,
                         String tin, String taxpayerName, String employerName, String employerTIN, String contact,
                         String employeeName, double salary, String declarationMonth, double totalIncome,
                         double assessedTax) {
        super(id, name, region, email, categoryName, rate, code, tin, taxpayerName, employerName, employerTIN, contact, employeeName, salary, declarationMonth, totalIncome);
        if (assessedTax < 0) throw new IllegalArgumentException("assessedTax>=0");
        this.assessedTax = assessedTax;
    }
    public double getAssessedTax(){return assessedTax;}
}

