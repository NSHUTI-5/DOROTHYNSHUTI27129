package id27129.q5;

public class Instructor extends Course {
    private String instructorName; private String email; private String phone;
    public Instructor(int id, String name, String code, String deptName, String deptHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone){
        super(id,name,code,deptName,deptHead,courseName,courseCode,credits);
        if (email==null || !email.contains("@")) throw new IllegalArgumentException("invalid email");
        if (phone==null || phone.length()!=10) throw new IllegalArgumentException("phone=10");
        this.instructorName=instructorName; this.email=email; this.phone=phone;
    }
}

