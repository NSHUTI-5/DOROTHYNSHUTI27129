package id27129.q5;

import java.util.Scanner;

public final class AttendanceSummary extends LeaveRequest {
    private String reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, String name, String code, String deptName, String deptHead, String courseName, String courseCode, int credits, String instructorName, String email, String phone, String studentName, String studentID, int age, String sessionDate, String topic, String status, String requestDate, String reason, boolean approved, String reportDate, int totalPresent, int totalAbsent){
        super(id,name,code,deptName,deptHead,courseName,courseCode,credits,instructorName,email,phone,studentName,studentID,age,sessionDate,topic,status,requestDate,reason,approved);
        if (totalPresent < 0 || totalAbsent < 0) throw new IllegalArgumentException("totals>=0");
        this.reportDate = reportDate; this.totalPresent = totalPresent; this.totalAbsent = totalAbsent;
    }

    public double generateSummary(int totalSessions) {
        if (totalSessions <= 0) return 0.0;
        return (totalPresent / (double) totalSessions) * 100.0;
    }

    public void printSummary() {
        System.out.println("=== Attendance Summary 27129 ===");
        System.out.println("Report Date: " + reportDate + " 27129");
        System.out.println("Total Present: " + totalPresent + " 27129");
        System.out.println("Total Absent: " + totalAbsent + " 27129");
        System.out.printf("Attendance: %.2f%% 27129%n", generateSummary(totalPresent + totalAbsent));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Student name: ");
            String sn = sc.nextLine();
            System.out.print("Student ID: ");
            String sid = sc.nextLine();
            System.out.print("Total present: ");
            int tp = Integer.parseInt(sc.nextLine());
            System.out.print("Total absent: ");
            int ta = Integer.parseInt(sc.nextLine());
            AttendanceSummary as = new AttendanceSummary(1, "Inst", "INS", "Dept", "Head", "Course", "C001", 3, "Dr A", "a@inst.edu", "0780000000", sn, sid, 20, "2025-11-19", "Topic", "Present", "2025-11-18", "N/A", false, "2025-11-19", tp, ta);
            as.printSummary();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " 27129");
        } finally {
            sc.close();
        }
    }
}

