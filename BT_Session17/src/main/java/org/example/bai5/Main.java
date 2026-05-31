package org.example.bai5;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Management management = new Management();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ NHÂN SỰ & DỰ ÁN =====");
            System.out.println("1. Thêm nhân viên mới");
            System.out.println("2. Thêm dự án mới");
            System.out.println("3. Phân công nhân viên vào dự án");
            System.out.println("4. Cập nhật lương nhân viên");
            System.out.println("5. Xem danh sách phân công chi tiết");
            System.out.println("6. Thoát");
            System.out.print("Vui lòng chọn chức năng (1-6): ");

            int choice = inputInt();

            try {
                switch (choice) {
                    case 1: addEmployeeMenu(); break;
                    case 2: addProjectMenu(); break;
                    case 3: assignMenu(); break;
                    case 4: updateSalaryMenu(); break;
                    case 5: showAssignmentsMenu(); break;
                    case 6:
                        System.out.println("Ứng dụng kết thúc. Tạm biệt!");
                        return;
                    default:
                        System.out.println("Lựa chọn không phù hợp, hãy nhập từ 1-6.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (Exception e) {
                System.err.println("❌ Lỗi kết nối hoặc xử lý dữ liệu: " + e.getMessage());
            }
        }
    }

    // --- CÁC PHƯƠNG THỨC BẪY LỖI ---
    private static int inputInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Dữ liệu đầu vào phải là số nguyên. Nhập lại: ");
            }
        }
    }

    private static double inputDouble() {
        while (true) {
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                if (val >= 0) return val;
                System.out.print("⚠️ Số tiền/Giá trị không được âm. Nhập lại: ");
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Dữ liệu đầu vào phải là số thực. Nhập lại: ");
            }
        }
    }

    private static String inputNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("⚠️ Trường dữ liệu này không được phép để trống!");
        }
    }

    // --- XỬ LÝ ĐIỀU HƯỚNG MENU ---
    private static void addEmployeeMenu() throws Exception {
        System.out.println("\n--- THÊM NHÂN VIÊN MỚI ---");
        String name = inputNonEmptyString("Nhập tên nhân viên: ");
        String dept = inputNonEmptyString("Nhập phòng ban: ");
        System.out.print("Nhập mức lương: ");
        double salary = inputDouble();

        management.addEmployee(new Employee(name, dept, salary));
    }

    private static void addProjectMenu() throws Exception {
        System.out.println("\n--- THÊM DỰ ÁN MỚI ---");
        String name = inputNonEmptyString("Nhập tên dự án: ");
        System.out.print("Nhập ngân sách dự án: ");
        double budget = inputDouble();

        management.addProject(new Project(name, budget));
    }

    private static void assignMenu() throws Exception {
        System.out.println("\n--- PHÂN CÔNG NHÂN VIÊN VÀO DỰ ÁN ---");
        System.out.print("Nhập mã nhân viên (Employee ID): ");
        int empId = inputInt();
        System.out.print("Nhập mã dự án (Project ID): ");
        int projId = inputInt();
        String role = inputNonEmptyString("Nhập vai trò đảm nhiệm (vĩ dụ: Developer, PM...): ");

        management.assignEmployeeToProject(empId, projId, role);
    }

    private static void updateSalaryMenu() throws Exception {
        System.out.println("\n--- CẬP NHẬT LƯƠNG NHÂN VIÊN ---");
        System.out.print("Nhập mã nhân viên cần sửa lương: ");
        int empId = inputInt();
        System.out.print("Nhập mức lương mới: ");
        double newSalary = inputDouble();

        management.updateEmployeeSalary(empId, newSalary);
    }

    private static void showAssignmentsMenu() throws Exception {
        System.out.println("\n--- DANH SÁCH PHÂN CÔNG NHÂN SỰ ---");
        List<Assignment> list = management.listEmployeesAndProjects();
        if (list.isEmpty()) {
            System.out.println("Hiện tại hệ thống chưa có dữ liệu phân công nào.");
        } else {
            for (Assignment a : list) {
                System.out.println(a);
            }
        }
    }
}
