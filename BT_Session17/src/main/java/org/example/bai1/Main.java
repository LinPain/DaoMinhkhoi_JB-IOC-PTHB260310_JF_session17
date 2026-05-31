package org.example.bai1;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final MovieManagement management = new MovieManagement();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ PHIM =====");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê danh sách phim");
            System.out.println("3. Cập nhật thông tin phim");
            System.out.println("4. Xóa phim");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");

            int choice = inputInt();

            try {
                switch (choice) {
                    case 1:
                        addMovieMenu();
                        break;
                    case 2:
                        listMoviesMenu();
                        break;
                    case 3:
                        updateMovieMenu();
                        break;
                    case 4:
                        deleteMovieMenu();
                        break;
                    case 5:
                        System.out.println("Tạm biệt!");
                        System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại từ 1-5.");
                }
            } catch (Exception e) {
                System.err.println("Đã xảy ra lỗi hệ thống: " + e.getMessage());
            }
        }
    }

    // Hàm hỗ trợ nhập số nguyên bảo mật, bẫy lỗi sai kiểu dữ liệu
    private static int inputInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Dữ liệu nhập vào phải là số nguyên. Vui lòng nhập lại: ");
            }
        }
    }

    // Hàm hỗ trợ nhập chuỗi, bẫy lỗi để trống giá trị bắt buộc
    private static String inputNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Giá trị này bắt buộc, không được để trống!");
        }
    }

    private static void addMovieMenu() throws Exception {
        System.out.println("\n--- THÊM PHIM MỚI ---");
        String title = inputNonEmptyString("Nhập tiêu đề phim: ");
        String director = inputNonEmptyString("Nhập đạo diễn: ");
        System.out.print("Nhập năm phát hành: ");
        int year = inputInt();

        management.addMovie(title, director, year);
        System.out.println("Thêm phim thành công!");
    }

    private static void listMoviesMenu() throws Exception {
        System.out.println("\n--- DANH SÁCH PHIM ---");
        List<Movie> movies = management.listMovies();
        if (movies.isEmpty()) {
            System.out.println("Hiện chưa có bộ phim nào trong cơ sở dữ liệu.");
        } else {
            for (Movie m : movies) {
                System.out.println(m);
            }
        }
    }

    private static void updateMovieMenu() throws Exception {
        System.out.println("\n--- CẬP NHẬT PHIM ---");
        System.out.print("Nhập ID phim cần sửa: ");
        int id = inputInt();

        String title = inputNonEmptyString("Nhập tiêu đề mới: ");
        String director = inputNonEmptyString("Nhập đạo diễn mới: ");
        System.out.print("Nhập năm phát hành mới: ");
        int year = inputInt();

        management.updateMovie(id, title, director, year);
        System.out.println("Cập nhật thông tin phim thành công!");
    }

    private static void deleteMovieMenu() throws Exception {
        System.out.println("\n--- XÓA PHIM ---");
        System.out.print("Nhập ID phim cần xóa: ");
        int id = inputInt();

        management.deleteMovie(id);
        System.out.println("Xóa phim thành công!");
    }
}
