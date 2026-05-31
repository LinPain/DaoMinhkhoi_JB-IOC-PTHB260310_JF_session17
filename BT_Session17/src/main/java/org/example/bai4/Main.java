package org.example.bai4;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final OrderManager manager = new OrderManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ CỬA HÀNG (SHOP_DB) =====");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Đăng ký khách hàng mới");
            System.out.println("3. Cập nhật thông tin khách hàng");
            System.out.println("4. Tạo đơn hàng mới (Tính tiền tự động)");
            System.out.println("5. Hiển thị tất cả đơn hàng");
            System.out.println("6. Tìm kiếm đơn hàng theo ID khách hàng");
            System.out.println("7. Thoát");
            System.out.print("Mời chọn chức năng (1-7): ");

            int choice = inputInt();

            try {
                switch (choice) {
                    case 1: addProductMenu(); break;
                    case 2: addCustomerMenu(); break;
                    case 3: updateCustomerMenu(); break;
                    case 4: createOrderMenu(); break;
                    case 5: listOrdersMenu(); break;
                    case 6: searchOrdersByCustomerMenu(); break;
                    case 7:
                        System.out.println("Chào tạm biệt!");
                        return;
                    default:
                        System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage()); // Hiển thị các lỗi nghiệp vụ chủ động check
            } catch (Exception e) {
                System.err.println("❌ Lỗi hệ thống hoặc CSDL (Trùng lặp email/Dữ liệu sai): " + e.getMessage());
            }
        }
    }

    // --- CÁC HÀM VALIDATION DỮ LIỆU ĐẦU VÀO ---
    private static int inputInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Dữ liệu phải là số nguyên. Vui lòng nhập lại: ");
            }
        }
    }

    private static double inputDouble() {
        while (true) {
            try {
                double val = Double.parseDouble(scanner.nextLine().trim());
                if (val > 0) return val;
                System.out.print("⚠️ Số tiền/Giá trị phải lớn hơn 0. Vui lòng nhập lại: ");
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Dữ liệu phải là số thực hợp lệ. Vui lòng nhập lại: ");
            }
        }
    }

    private static String inputNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("⚠️ Lỗi: Không được để trống dữ liệu trường này!");
        }
    }

    // --- XỬ LÝ MENU CHI TIẾT ---
    private static void addProductMenu() throws Exception {
        System.out.println("\n--- THÊM SẢN PHẨM ---");
        String name = inputNonEmptyString("Nhập tên sản phẩm: ");
        System.out.print("Nhập giá sản phẩm: ");
        double price = inputDouble();

        manager.addProduct(new Product(name, price));
    }

    private static void addCustomerMenu() throws Exception {
        System.out.println("\n--- ĐĂNG KÝ KHÁCH HÀNG ---");
        String name = inputNonEmptyString("Nhập tên khách hàng: ");
        String email = inputNonEmptyString("Nhập email khách hàng: ");

        manager.addCustomer(new Customer(name, email));
    }

    private static void updateCustomerMenu() throws Exception {
        System.out.println("\n--- CẬP NHẬT KHÁCH HÀNG ---");
        System.out.print("Nhập ID khách hàng cần cập nhật: ");
        int id = inputInt();
        String name = inputNonEmptyString("Nhập tên mới: ");
        String email = inputNonEmptyString("Nhập email mới: ");

        manager.updateCustomer(id, new Customer(name, email));
    }

    private static void createOrderMenu() throws Exception {
        System.out.println("\n--- TẠO ĐƠN HÀNG MỚI ---");
        System.out.print("Nhập mã khách hàng (Customer ID): ");
        int customerId = inputInt();

        System.out.print("Nhập mã sản phẩm cần mua (Product ID): ");
        int productId = inputInt();

        System.out.print("Nhập số lượng mua: ");
        int quantity = inputInt();
        if (quantity <= 0) {
            System.out.println("❌ Số lượng mua phải lớn hơn 0!");
            return;
        }

        // Thực hiện tính toán tổng tiền tự động dựa trên Database dữ liệu thực tế
        double price = manager.getProductPrice(productId);
        if (price == -1) {
            System.out.println("❌ Lỗi: Mã sản phẩm không tồn tại!");
            return;
        }

        double totalAmount = price * quantity;
        System.out.printf("💰 Đơn giá sản phẩm: %,.2f VND | Tổng tiền tính toán: %,.2f VND\n", price, totalAmount);

        // Tiến hành lưu thông tin hóa đơn đặt hàng
        manager.createOrder(new Order(customerId, totalAmount));
    }

    private static void listOrdersMenu() throws Exception {
        System.out.println("\n--- DANH SÁCH TOÀN BỘ ĐƠN HÀNG ---");
        List<Order> list = manager.listAllOrders();
        if (list.isEmpty()) {
            System.out.println("Chưa có đơn hàng nào hệ thống.");
        } else {
            for (Order o : list) System.out.println(o);
        }
    }

    private static void searchOrdersByCustomerMenu() throws Exception {
        System.out.println("\n--- TÌM ĐƠN HÀNG THEO MÃ KHÁCH HÀNG ---");
        System.out.print("Nhập ID khách hàng cần kiểm tra: ");
        int customerId = inputInt();

        List<Order> list = manager.getOrdersByCustomer(customerId);
        if (list.isEmpty()) {
            System.out.println("Khách hàng này hiện chưa thực hiện đơn đặt hàng nào.");
        } else {
            System.out.println("🔍 Đã tìm thấy " + list.size() + " đơn hàng của khách hàng này:");
            for (Order o : list) System.out.println(o);
        }
    }
}
