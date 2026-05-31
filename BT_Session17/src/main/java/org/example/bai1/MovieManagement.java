package org.example.bai1;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieManagement {
    // Thay đổi thông tin URL, user, password phù hợp với DB của bạn
    private static final String URL = "jdbc:postgresql://localhost:5432/your_database_name";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 1. Thêm phim sử dụng CallableStatement (CALL procedure)
    public void addMovie(String title, String director, int year) throws SQLException {
        String sql = "{call add_movie(?, ?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setString(1, title);
            cstmt.setString(2, director);
            cstmt.setInt(3, year);
            cstmt.execute();
        }
    }

    // 2. Sửa phim
    public void updateMovie(int id, String title, String director, int year) throws SQLException {
        String sql = "{call update_movie(?, ?, ?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, id);
            cstmt.setString(2, title);
            cstmt.setString(3, director);
            cstmt.setInt(4, year);
            cstmt.execute();
        }
    }

    // 3. Xóa phim
    public void deleteMovie(int id) throws SQLException {
        String sql = "{call delete_movie(?)}";
        try (Connection conn = getConnection();
             CallableStatement cstmt = conn.prepareCall(sql)) {

            cstmt.setInt(1, id);
            cstmt.execute();
        }
    }

    // 4. Liệt kê phim (Vì list_movies trả về bảng, ta dùng ResultSet từ Function)
    public List<Movie> listMovies() throws SQLException {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM list_movies()"; // Gọi function trả về table trong Postgres

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String director = rs.getString("director");
                int year = rs.getInt("release_year");
                movies.add(new Movie(id, title, director, year));
            }
        }
        return movies;
    }
}
