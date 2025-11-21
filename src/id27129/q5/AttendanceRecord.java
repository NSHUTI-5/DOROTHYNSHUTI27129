package id27129.q5;

public class AttendanceRecord extends ClassSession {
    private String status; // Present/Absent
    public AttendanceRecord(int id, String name, String code, String deptName, String deptHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, String sessionDate, String topic, String status){
        super(id,name,code,deptName,deptHead,courseName,courseCode,credits,instructorName,email,phone,studentName,studentID,age,sessionDate,topic);
        if (!"Present".equalsIgnoreCase(status) && !"Absent".equalsIgnoreCase(status)) throw new IllegalArgumentException("status invalid");
        this.status = status;
    }
    public String getStatus(){return status;}
}
