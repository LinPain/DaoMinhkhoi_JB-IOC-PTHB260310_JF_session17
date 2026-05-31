package org.example.bai3;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookManager {
    // Thay đổi URL theo chuẩn PostgreSQL (Cổng mặc định là 5432)
    private static final String URL = "jdbc:postgresql://localhost:5432/library_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password"; // Thay bằng password Postgres của bạn

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Kiểm tra trùng tên sách và tác giả
    private boolean isBookExists(String title, String author) throws SQLException {
        String sql = "SELECT COUNT(*) FROM books WHERE title = ? AND author = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    // Kiểm tra xem ID sách có tồn tại không
    private boolean isIdExists(int id) throws SQLException {
        String sql = "SELECT COUNT(*) FROM books WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    // 1. Thêm sách mới (có kiểm tra trùng lặp)
    public boolean addBook(Book book) throws SQLException {
        if (isBookExists(book.getTitle(), book.getAuthor())) {
            System.out.println("❌ Lỗi: Cuốn sách này đã tồn tại trong thư viện!");
            return false;
        }

        String sql = "INSERT INTO books (title, author, published_year, price) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPublishedYear());
            pstmt.setDouble(4, book.getPrice());
            return pstmt.executeUpdate() > 0;
        }
    }

    // 2. Cập nhật thông tin sách
    public boolean updateBook(int id, Book book) throws SQLException {
        if (!isIdExists(id)) {
            System.out.println("❌ Lỗi: Không tìm thấy sách có ID = " + id + " để cập nhật!");
            return false;
        }

        String sql = "UPDATE books SET title = ?, author = ?, published_year = ?, price = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPublishedYear());
            pstmt.setDouble(4, book.getPrice());
            pstmt.setInt(5, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    // 3. Xóa sách theo ID
    public boolean deleteBook(int id) throws SQLException {
        if (!isIdExists(id)) {
            System.out.println("❌ Lỗi: Không tìm thấy sách có ID = " + id + " để xóa!");
            return false;
        }

        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    // 4. Tìm kiếm sách theo tác giả (Sử dụng ILIKE trong Postgres để tìm kiếm không phân biệt hoa thường)
    public List<Book> findBooksByAuthor(String author) throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE author ILIKE ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, "%" + author + "%");
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    books.add(new Book(
                            rs.getInt("id"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getInt("published_year"),
                            rs.getDouble("price")
                    ));
                }
            }
        }
        return books;
    }

    // 5. Hiển thị tất cả sách
    public List<Book> listAllBooks() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books ORDER BY id ASC";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("published_year"),
                        rs.getDouble("price")
                ));
            }
        }
        return books;
    }
}
