package id27129.q5;

public class Student extends Instructor {
    private String studentName; private String studentID; private int age;
    public Student(int id, String name, String code, String deptName, String deptHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age){
        super(id,name,code,deptName,deptHead,courseName,courseCode,credits,instructorName,email,phone);
        if (age <= 0) throw new IllegalArgumentException("age>0");
        this.studentName=studentName; this.studentID=studentID; this.age=age;
    }
    public String getStudentID(){return studentID;}
}
