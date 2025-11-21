package id27129.q3;

public class Employee extends Employer {
    private String employeeName;
    private double salary;
    public Employee(int id, String name, String region, String email, String categoryName, double rate, String code,
                    String tin, String taxpayerName, String employerName, String employerTIN, String contact,
                    String employeeName, double salary) {
        super(id, name, region, email, categoryName, rate, code, tin, taxpayerName, employerName, employerTIN, contact);
        if (salary <= 0) throw new IllegalArgumentException("salary>0");
        this.employeeName = employeeName; this.salary = salary;
    }
    public double getSalary(){return salary;}
}

