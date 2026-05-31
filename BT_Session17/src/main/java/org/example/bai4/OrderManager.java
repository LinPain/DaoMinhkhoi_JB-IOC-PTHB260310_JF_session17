package org.example.bai4;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/shop_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // --- TIỆN ÍCH HỖ TRỢ NGHIỆP VỤ ---
    public boolean isProductExists(String name) throws SQLException {
        String sql = "SELECT COUNT(*) FROM products WHERE name = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    public boolean isCustomerExists(int id) throws SQLException {
        String sql = "SELECT COUNT(*) FROM customers WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    public double getProductPrice(int productId) throws SQLException {
        String sql = "SELECT price FROM products WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, productId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getDouble("price");
            }
        }
        return -1; // Không tìm thấy sản phẩm
    }

    // --- CÁC CHỨC NĂNG THEO YÊU CẦU ---

    // 1. Thêm sản phẩm mới (Có check trùng tên)
    public void addProduct(Product product) throws SQLException {
        if (isProductExists(product.getName())) {
            throw new IllegalArgumentException("❌ Tên sản phẩm '" + product.getName() + "' đã tồn tại trên hệ thống!");
        }
        String sql = "INSERT INTO products (name, price) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, product.getName());
            pstmt.setDouble(2, product.getPrice());
            pstmt.executeUpdate();
            System.out.println("🎉 Thêm sản phẩm thành công!");
        }
    }

    // 2. Cập nhật thông tin khách hàng (Có check tồn tại)
    public void updateCustomer(int customerId, Customer customer) throws SQLException {
        if (!isCustomerExists(customerId)) {
            throw new IllegalArgumentException("❌ Không tồn tại khách hàng có ID: " + customerId);
        }
        String sql = "UPDATE customers SET name = ?, email = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.setInt(3, customerId);
            pstmt.executeUpdate();
            System.out.println("🎉 Cập nhật thông tin khách hàng thành công!");
        }
    }

    // Thêm khách hàng (Tiện ích bổ sung để có data test đơn hàng)
    public void addCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (name, email) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, customer.getName());
            pstmt.setString(2, customer.getEmail());
            pstmt.executeUpdate();
            System.out.println("🎉 Thêm khách hàng thành công!");
        }
    }

    // 3. Tạo đơn hàng mới
    public void createOrder(Order order) throws SQLException {
        if (!isCustomerExists(order.getCustomerId())) {
            throw new IllegalArgumentException("❌ Không thể tạo đơn hàng! Mã khách hàng không tồn tại.");
        }
        String sql = "INSERT INTO orders (customer_id, order_date, total_amount) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, order.getCustomerId());
            pstmt.setDate(2, Date.valueOf(order.getOrderDate()));
            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.executeUpdate();
            System.out.println("🎉 Tạo đơn hàng thành công!");
        }
    }

    // 4. Hiển thị toàn bộ danh sách đơn hàng (Có JOIN lấy tên khách hàng)
    public List<Order> listAllOrders() throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT o.id, o.customer_id, o.order_date, o.total_amount, c.name AS customer_name " +
                "FROM orders o JOIN customers c ON o.customer_id = c.id ORDER BY o.id DESC";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                orders.add(new Order(
                        rs.getInt("id"),
                        rs.getInt("customer_id"),
                        rs.getObject("order_date", java.time.LocalDate.class),
                        rs.getDouble("total_amount"),
                        rs.getString("customer_name")
                ));
            }
        }
        return orders;
    }

    // 5. Tìm kiếm đơn hàng theo khách hàng cụ thể
    public List<Order> getOrdersByCustomer(int customerId) throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT o.id, o.customer_id, o.order_date, o.total_amount, c.name AS customer_name " +
                "FROM orders o JOIN customers c ON o.customer_id = c.id WHERE o.customer_id = ? ORDER BY o.id DESC";

        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, customerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    orders.add(new Order(
                            rs.getInt("id"),
                            rs.getInt("customer_id"),
                            rs.getObject("order_date", java.time.LocalDate.class),
                            rs.getDouble("total_amount"),
                            rs.getString("customer_name")
                    ));
                }
            }
        }
        return orders;
    }
}
