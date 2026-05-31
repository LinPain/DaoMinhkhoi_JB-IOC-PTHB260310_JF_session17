package org.example.bai4;

import java.time.LocalDate;

public class Order {
    private int id;
    private int customerId;
    private LocalDate orderDate;
    private double totalAmount;
    private String customerName; // Thuộc tính bổ trợ để hiển thị kèm tên KH khi listAllOrders

    // Constructor dùng để tạo đơn hàng mới
    public Order(int customerId, double totalAmount) {
        this.customerId = customerId;
        this.orderDate = LocalDate.now();
        this.totalAmount = totalAmount;
    }

    // Constructor đầy đủ khi đọc từ DB
    public Order(int id, int customerId, LocalDate orderDate, double totalAmount, String customerName) {
        this.id = id;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.customerName = customerName;
    }

    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public LocalDate getOrderDate() { return orderDate; }
    public double getTotalAmount() { return totalAmount; }

    @Override
    public String toString() {
        return String.format("Mã ĐH: %-4d | Khách hàng: %-15s | Ngày đặt: %-12s | Tổng tiền: %,.2f VND",
                id, (customerName != null ? customerName : "ID " + customerId), orderDate, totalAmount);
    }
}