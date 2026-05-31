package org.example.bai6;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final StudentManager manager = new StudentManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== HỆ THỐNG ĐĂNG KÝ HỌC & QUẢN LÝ ĐIỂM =====");
            System.out.println("1. Thêm sinh viên mới");
            System.out.println("2. Thêm khóa học mới");
            System.out.println("3. Đăng ký môn học (Ghi danh)");
            System.out.println("4. Cập nhật điểm thi môn học");
            System.out.println("5. Xuất bảng điểm chi tiết");
            System.out.println("6. Thoát");
            System.out.print("Vui lòng nhập lựa chọn của bạn (1-6): ");

            int choice = inputInt();

            try {
                switch (choice) {
                    case 1: addStudentMenu(); break;
                    case 2: addCourseMenu(); break;
                    case 3: enrollMenu(); break;
                    case 4: updateGradeMenu(); break;
                    case 5: showReportMenu(); break;
                    case 6:
                        System.out.println("Hệ thống đóng. Chúc bạn một ngày tốt lành!");
                        return;
                    default:
                        System.out.println("Lựa chọn sai, vui lòng chọn lại số từ 1 đến 6.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.err.println("❌ Đã xảy ra sự cố dữ liệu hoặc hệ thống: " + e.getMessage());
            }
        }
    }

    // --- PHƯƠNG THỨC HỖ TRỢ TRÁNH LỖI NHẬP LIỆU ---
    private static int inputInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Lỗi: Định dạng phải là số nguyên. Nhập lại: ");
            }
        }
    }

    private static double inputGrade() {
        while (true) {
            try {
                double score = Double.parseDouble(scanner.nextLine().trim());
                if (score >= 0 && score <= 10) return score;
                System.out.print("⚠️ Thang điểm hợp lệ phải nằm trong khoảng [0.0 -> 10.0]. Nhập lại: ");
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Định dạng điểm số chưa đúng (Ví dụ: 8.5). Nhập lại: ");
            }
        }
    }

    private static String inputNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("⚠️ Lỗi: Không được để trống thông tin mục này!");
        }
    }

    // --- LUỒNG MENU ĐIỀU HƯỚNG ---
    private static void addStudentMenu() throws Exception {
        System.out.println("\n--- THÊM SINH VIÊN MỚI ---");
        String name = inputNonEmptyString("Nhập họ tên sinh viên: ");
        String email = inputNonEmptyString("Nhập email sinh viên: ");
        manager.addStudent(new Student(name, email));
    }

    private static void addCourseMenu() throws Exception {
        System.out.println("\n--- THÊM KHÓA HỌC MỚI ---");
        String title = inputNonEmptyString("Nhập tiêu đề môn học: ");
        System.out.print("Nhập số tín chỉ: ");
        int credits = inputInt();
        if (credits <= 0) {
            System.out.println("❌ Tín chỉ môn học phải lớn hơn 0!");
            return;
        }
        manager.addCourse(new Course(title, credits));
    }

    private static void enrollMenu() throws Exception {
        System.out.println("\n--- GHI DANH MÔN HỌC ---");
        System.out.print("Nhập mã số sinh viên (Student ID): ");
        int studentId = inputInt();
        System.out.print("Nhập mã số môn học (Course ID): ");
        int courseId = inputInt();

        manager.enrollStudent(studentId, courseId);
    }

    private static void updateGradeMenu() throws Exception {
        System.out.println("\n--- CẬP NHẬT ĐIỂM SỐ ---");
        System.out.print("Nhập mã số sinh viên (Student ID): ");
        int studentId = inputInt();
        System.out.print("Nhập mã số môn học (Course ID): ");
        int courseId = inputInt();
        System.out.print("Nhập số điểm thi: ");
        double grade = inputGrade();

        manager.updateStudentGrade(studentId, courseId, grade);
    }

    private static void showReportMenu() throws Exception {
        System.out.println("\n--- BẢNG ĐIỂM CHI TIẾT HỆ THỐNG ---");
        List<Enrollment> list = manager.listStudentsAndGrades();
        if (list.isEmpty()) {
            System.out.println("Chưa có bản ghi dữ liệu đăng ký môn học nào.");
        } else {
            for (Enrollment e : list) {
                System.out.println(e);
            }
        }
    }
}
