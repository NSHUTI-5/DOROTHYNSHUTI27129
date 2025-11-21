package id27129.q5;

public class ClassSession extends Student {
    private String sessionDate;
    private String topic;
    public ClassSession(int id, String name, String code, String deptName, String deptHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, String sessionDate, String topic){
        super(id,name,code,deptName,deptHead,courseName,courseCode,credits,instructorName,email,phone,studentName,studentID,age);
        if (sessionDate==null || topic==null) throw new IllegalArgumentException("session info required");
        this.sessionDate = sessionDate; this.topic = topic;
    }
}

