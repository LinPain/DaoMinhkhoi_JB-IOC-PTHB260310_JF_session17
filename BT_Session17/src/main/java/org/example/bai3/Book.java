package org.example.bai3;

public class Book {
    private int id;
    private String title;
    private String author;
    private int publishedYear;
    private double price;

    // Constructor khi tạo mới (chưa có ID từ Database)
    public Book(String title, String author, int publishedYear, double price) {
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    // Constructor đầy đủ khi đọc từ Database (đã có ID)
    public Book(int id, String title, String author, int publishedYear, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.price = price;
    }

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPublishedYear() { return publishedYear; }
    public void setPublishedYear(int publishedYear) { this.publishedYear = publishedYear; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Sách: %-25s | Tác giả: %-20s | Năm XB: %-6d | Giá: %,.2f VND",
                id, title, author, publishedYear, price);
    }
}
