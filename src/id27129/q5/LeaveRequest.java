package id27129.q5;

public class LeaveRequest extends AttendanceRecord {
    private String requestDate; private String reason; private boolean approved;
    public LeaveRequest(int id, String name, String code, String deptName, String deptHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, String sessionDate, String topic, String status, String requestDate, String reason, boolean approved){
        super(id,name,code,deptName,deptHead,courseName,courseCode,credits,instructorName,email,phone,studentName,studentID,age,sessionDate,topic,status);
        if (reason==null || reason.isEmpty()) throw new IllegalArgumentException("reason required");
        this.requestDate=requestDate; this.reason=reason; this.approved=approved;
    }
}

