package id27129.q3;

public class TaxDeclaration extends Employee {
    private String declarationMonth;
    private double totalIncome;
    public TaxDeclaration(int id, String name, String region, String email, String categoryName, double rate, String code,
                          String tin, String taxpayerName, String employerName, String employerTIN, String contact,
                          String employeeName, double salary, String declarationMonth, double totalIncome) {
        super(id, name, region, email, categoryName, rate, code, tin, taxpayerName, employerName, employerTIN, contact, employeeName, salary);
        if (totalIncome < 0) throw new IllegalArgumentException("income>=0");
        this.declarationMonth = declarationMonth; this.totalIncome = totalIncome;
    }
}

