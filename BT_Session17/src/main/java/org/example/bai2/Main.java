package org.example.bai2;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final TaskManagement management = new TaskManagement();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== ỨNG DỤNG QUẢN LÝ TO-DO LIST =====");
            System.out.println("1. Thêm công việc");
            System.out.println("2. Liệt kê danh sách công việc");
            System.out.println("3. Cập nhật trạng thái công việc");
            System.out.println("4. Xóa công việc");
            System.out.println("5. Tìm kiếm công việc theo tên");
            System.out.println("6. Xem thống kê tiến độ");
            System.out.println("7. Thoát");
            System.out.print("Vui lòng chọn chức năng (1-7): ");

            int choice = inputInt();

            try {
                switch (choice) {
                    case 1: addTaskMenu(); break;
                    case 2: printList(management.listTasks(), "DANH SÁCH CÔNG VIỆC"); break;
                    case 3: updateStatusMenu(); break;
                    case 4: deleteTaskMenu(); break;
                    case 5: searchTaskMenu(); break;
                    case 6: management.taskStatistics(); break;
                    case 7:
                        System.out.println("Cảm ơn bạn đã sử dụng ứng dụng!");
                        return;
                    default:
                        System.out.println("Lựa chọn sai, vui lòng chọn từ 1 đến 7.");
                }
            } catch (Exception e) {
                System.err.println("Đã xảy ra lỗi: " + e.getMessage());
            }
        }
    }

    // Bẫy lỗi nhập số nguyên
    private static int inputInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Dữ liệu phải là số nguyên hợp lệ. Vui lòng nhập lại: ");
            }
        }
    }

    // Bẫy lỗi nhập trống dữ liệu bắt buộc
    private static String inputNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Lỗi: Trường này bắt buộc, không được để trống!");
        }
    }

    // Chọn trạng thái chuẩn hóa, tránh việc người dùng nhập lung tung chữ
    private static String inputStatus() {
        while (true) {
            System.out.println("Chọn trạng thái công việc:");
            System.out.println("1. Chưa hoàn thành");
            System.out.println("2. Đã hoàn thành");
            System.out.print("Lựa chọn của bạn (1-2): ");
            int choice = inputInt();
            if (choice == 1) return "chưa hoàn thành";
            if (choice == 2) return "đã hoàn thành";
            System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
        }
    }

    private static void printList(List<Task> tasks, String title) {
        System.out.println("\n--- " + title + " ---");
        if (tasks.isEmpty()) {
            System.out.println("Không tìm thấy dữ liệu phù hợp.");
        } else {
            for (Task t : tasks) {
                System.out.println(t);
            }
        }
    }

    private static void addTaskMenu() throws Exception {
        System.out.println("\n--- THÊM CÔNG VIỆC MỚI ---");
        String name = inputNonEmptyString("Nhập tên công việc: ");
        String status = inputStatus();
        management.addTask(name, status);
        System.out.println("Thêm công việc thành công!");
    }

    private static void updateStatusMenu() throws Exception {
        System.out.println("\n--- CẬP NHẬT TRẠNG THÁI ---");
        System.out.print("Nhập ID công việc cần cập nhật: ");
        int id = inputInt();
        String status = inputStatus();
        management.updateTaskStatus(id, status);
        System.out.println("Cập nhật trạng thái thành công!");
    }

    private static void deleteTaskMenu() throws Exception {
        System.out.println("\n--- XÓA CÔNG VIỆC ---");
        System.out.print("Nhập ID công việc cần xóa: ");
        int id = inputInt();
        management.deleteTask(id);
        System.out.println("Xóa công việc thành công!");
    }

    private static void searchTaskMenu() throws Exception {
        System.out.println("\n--- TÌM KIẾM CÔNG VIỆC ---");
        String keyword = inputNonEmptyString("Nhập từ khóa tên công việc cần tìm: ");
        List<Task> result = management.searchTaskByName(keyword);
        printList(result, "KẾT QUẢ TÌM KIẾM");
    }
}
