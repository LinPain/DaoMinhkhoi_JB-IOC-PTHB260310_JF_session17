package org.example.bai3;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final BookManager manager = new BookManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ THƯ VIỆN SÁCH =====");
            System.out.println("1. Thêm sách mới");
            System.out.println("2. Hiển thị tất cả sách");
            System.out.println("3. Cập nhật thông tin sách");
            System.out.println("4. Xóa sách khỏi hệ thống");
            System.out.println("5. Tìm kiếm sách theo tác giả");
            System.out.println("6. Thoát");
            System.out.print("Mời bạn chọn chức năng (1-6): ");

            int choice = inputInt();

            try {
                switch (choice) {
                    case 1: addBookMenu(); break;
                    case 2: showAllBooksMenu(); break;
                    case 3: updateBookMenu(); break;
                    case 4: deleteBookMenu(); break;
                    case 5: searchBookMenu(); break;
                    case 6:
                        System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 1 đến 6.");
                }
            } catch (Exception e) {
                System.err.println("Đã có lỗi xảy ra kết nối: " + e.getMessage());
            }
        }
    }

    // Bẫy lỗi nhập số nguyên
    private static int inputInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Lỗi: Phải nhập số nguyên hợp lệ. Vui lòng nhập lại: ");
            }
        }
    }

    // Bẫy lỗi nhập số thực (cho giá tiền)
    private static double inputDouble() {
        while (true) {
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                if (val >= 0) return val;
                System.out.print("⚠️ Lỗi: Giá tiền không được là số âm. Nhập lại: ");
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Lỗi: Phải nhập số thực hợp lệ (ví dụ: 50000). Nhập lại: ");
            }
        }
    }

    // Bẫy lỗi chuỗi trống
    private static String inputNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("⚠️ Lỗi: Nội dung này không được phép để trống!");
        }
    }

    private static void addBookMenu() throws Exception {
        System.out.println("\n--- THÊM SÁCH MỚI ---");
        String title = inputNonEmptyString("Nhập tên sách: ");
        String author = inputNonEmptyString("Nhập tên tác giả: ");
        System.out.print("Nhập năm xuất bản: ");
        int year = inputInt();
        System.out.print("Nhập giá bán: ");
        double price = inputDouble();

        // Đóng gói dữ liệu vào đối tượng Book đúng chuẩn OOP
        Book newBook = new Book(title, author, year, price);
        if (manager.addBook(newBook)) {
            System.out.println("🎉 Thêm sách thành công!");
        }
    }

    private static void showAllBooksMenu() throws Exception {
        System.out.println("\n--- DANH SÁCH TOÀN BỘ SÁCH ---");
        List<Book> list = manager.listAllBooks();
        if (list.isEmpty()) {
            System.out.println("Thư viện hiện đang trống.");
        } else {
            for (Book b : list) System.out.println(b);
        }
    }

    private static void updateBookMenu() throws Exception {
        System.out.println("\n--- CẬP NHẬT THÔNG TIN SÁCH ---");
        System.out.print("Nhập ID của cuốn sách cần cập nhật: ");
        int id = inputInt();

        String title = inputNonEmptyString("Nhập tên sách mới: ");
        String author = inputNonEmptyString("Nhập tên tác giả mới: ");
        System.out.print("Nhập năm xuất bản mới: ");
        int year = inputInt();
        System.out.print("Nhập giá bán mới: ");
        double price = inputDouble();

        Book updatedBook = new Book(title, author, year, price);
        if (manager.updateBook(id, updatedBook)) {
            System.out.println("🎉 Cập nhật thông tin thành công!");
        }
    }

    private static void deleteBookMenu() throws Exception {
        System.out.println("\n--- XÓA SÁCH KHỎI THƯ VIỆN ---");
        System.out.print("Nhập ID cuốn sách muốn xóa: ");
        int id = inputInt();

        if (manager.deleteBook(id)) {
            System.out.println("🎉 Đã xóa cuốn sách thành công!");
        }
    }

    private static void searchBookMenu() throws Exception {
        System.out.println("\n--- TÌM KIẾM THEO TÁC GIẢ ---");
        String author = inputNonEmptyString("Nhập tên tác giả cần tìm: ");

        List<Book> result = manager.findBooksByAuthor(author);
        if (result.isEmpty()) {
            System.out.println("Không tìm thấy cuốn sách nào thuộc về tác giả: " + author);
        } else {
            System.out.println("🔍 Đã tìm thấy " + result.size() + " kết quả:");
            for (Book b : result) System.out.println(b);
        }
    }
}
