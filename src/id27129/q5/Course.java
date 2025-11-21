package id27129.q5;

public class Course extends Department {
    private String courseName; private String courseCode; private int credits;
    public Course(int id, String name, String code, String deptName, String deptHead, String courseName, String courseCode, int credits){
        super(id,name,code,deptName,deptHead);
        if (credits <= 0) throw new IllegalArgumentException("credits>0");
        this.courseName=courseName; this.courseCode=courseCode; this.credits=credits;
    }
}

