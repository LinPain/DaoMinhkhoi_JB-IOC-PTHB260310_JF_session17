package org.example.bai6;

public class Enrollment {
    private int studentId;
    private int courseId;
    private Double grade; // Dùng kiểu Double đối tượng để có thể nhận giá trị null

    // Thuộc tính bổ trợ để in báo cáo ra console
    private String studentName;
    private String courseTitle;

    public Enrollment(int studentId, int courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public Enrollment(String studentName, String courseTitle, Double grade) {
        this.studentName = studentName;
        this.courseTitle = courseTitle;
        this.grade = grade;
    }

    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public Double getGrade() { return grade; }

    @Override
    public String toString() {
        String gradeStr = (grade == null) ? "Chưa có điểm" : String.format("%.2f", grade);
        return String.format("Sinh viên: %-20s | Môn học: %-25s | Điểm số: %s", studentName, courseTitle, gradeStr);
    }
}
