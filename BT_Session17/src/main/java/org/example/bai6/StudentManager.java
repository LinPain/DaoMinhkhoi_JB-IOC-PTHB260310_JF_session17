package org.example.bai6;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/school_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // --- HÀM KIỂM TRA TỒN TẠI DÙNG CHUNG ---
    private boolean checkExists(String sql, Object param) throws SQLException {
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setObject(1, param);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    public boolean isEmailExists(String email) throws SQLException {
        return checkExists("SELECT COUNT(*) FROM students WHERE email = ?", email);
    }

    public boolean isCourseTitleExists(String title) throws SQLException {
        return checkExists("SELECT COUNT(*) FROM courses WHERE title = ?", title);
    }

    public boolean isStudentIdExists(int id) throws SQLException {
        return checkExists("SELECT COUNT(*) FROM students WHERE id = ?", id);
    }

    public boolean isCourseIdExists(int id) throws SQLException {
        return checkExists("SELECT COUNT(*) FROM courses WHERE id = ?", id);
    }

    public boolean isAlreadyEnrolled(int studentId, int courseId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM enrollments WHERE student_id = ? AND course_id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, courseId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    // --- CÁC CHỨC NĂNG THEO YÊU CẦU ---

    // 1. Thêm sinh viên mới
    public void addStudent(Student student) throws SQLException {
        if (isEmailExists(student.getEmail())) {
            throw new IllegalArgumentException("❌ Lỗi: Email '" + student.getEmail() + "' đã được sử dụng trên hệ thống!");
        }
        String sql = "INSERT INTO students (name, email) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.executeUpdate();
            System.out.println("🎉 Thêm sinh viên mới thành công!");
        }
    }

    // 2. Thêm khóa học mới
    public void addCourse(Course course) throws SQLException {
        if (isCourseTitleExists(course.getTitle())) {
            throw new IllegalArgumentException("❌ Lỗi: Tên khóa học '" + course.getTitle() + "' đã tồn tại!");
        }
        String sql = "INSERT INTO courses (title, credits) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, course.getTitle());
            pstmt.setInt(2, course.getCredits());
            pstmt.executeUpdate();
            System.out.println("🎉 Thêm khóa học mới thành công!");
        }
    }

    // 3. Ghi danh sinh viên vào khóa học
    public void enrollStudent(int studentId, int courseId) throws SQLException {
        if (!isStudentIdExists(studentId)) {
            throw new IllegalArgumentException("❌ Lỗi: Không tồn tại mã sinh viên ID = " + studentId);
        }
        if (!isCourseIdExists(courseId)) {
            throw new IllegalArgumentException("❌ Lỗi: Không tồn tại mã môn học ID = " + courseId);
        }
        if (isAlreadyEnrolled(studentId, courseId)) {
            throw new IllegalArgumentException("❌ Lỗi: Sinh viên này đã đăng ký khóa học này rồi!");
        }

        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            pstmt.setInt(2, courseId);
            pstmt.executeUpdate();
            System.out.println("🎉 Ghi danh sinh viên vào khóa học thành công!");
        }
    }

    // 4. Cập nhật điểm số
    public void updateStudentGrade(int studentId, int courseId, double grade) throws SQLException {
        if (!isAlreadyEnrolled(studentId, courseId)) {
            throw new IllegalArgumentException("❌ Lỗi: Sinh viên chưa đăng ký khóa học này nên không thể nhập điểm!");
        }
        String sql = "UPDATE enrollments SET grade = ? WHERE student_id = ? AND course_id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, grade);
            pstmt.setInt(2, studentId);
            pstmt.setInt(3, courseId);
            pstmt.executeUpdate();
            System.out.println("🎉 Cập nhật điểm thành công!");
        }
    }

    // 5. Hiển thị danh sách sinh viên & điểm số (Sử dụng JOIN 3 bảng)
    public List<Enrollment> listStudentsAndGrades() throws SQLException {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT s.name AS student_name, c.title AS course_title, e.grade " +
                "FROM enrollments e " +
                "JOIN students s ON e.student_id = s.id " +
                "JOIN courses c ON e.course_id = c.id " +
                "ORDER BY s.name ASC";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                // Nhớ bài học trước: sử dụng getObject với kiểu đối tượng Double để xử lý an toàn giá trị NULL
                Double gradeVal = rs.getObject("grade", Double.class);

                list.add(new Enrollment(
                        rs.getString("student_name"),
                        rs.getString("course_title"),
                        gradeVal
                ));
            }
        }
        return list;
    }
}
