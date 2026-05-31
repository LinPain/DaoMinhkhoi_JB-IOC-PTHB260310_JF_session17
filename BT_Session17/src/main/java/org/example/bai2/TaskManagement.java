package org.example.bai2;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManagement {
    private static final String URL = "jdbc:postgresql://localhost:5432/todo_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password"; // Thay bằng password của bạn

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 1. Thêm công việc
    public void addTask(String taskName, String status) throws SQLException {
        String sql = "{call add_task(?, ?)}";
        try (Connection conn = getConnection(); CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setString(1, taskName);
            cstmt.setString(2, status);
            cstmt.execute();
        }
    }

    // 2. Cập nhật trạng thái công việc
    public void updateTaskStatus(int taskId, String status) throws SQLException {
        String sql = "{call update_task_status(?, ?)}";
        try (Connection conn = getConnection(); CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, taskId);
            cstmt.setString(2, status);
            cstmt.execute();
        }
    }

    // 3. Xóa công việc
    public void deleteTask(int taskId) throws SQLException {
        String sql = "{call delete_task(?)}";
        try (Connection conn = getConnection(); CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, taskId);
            cstmt.execute();
        }
    }

    // Helper method để tránh lặp code khi đọc danh sách Task từ ResultSet
    private List<Task> getTaskList(String sql, String param) throws SQLException {
        List<Task> tasks = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (param != null) {
                pstmt.setString(1, param);
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    tasks.add(new Task(
                            rs.getInt("id"),
                            rs.getString("task_name"),
                            rs.getString("status")
                    ));
                }
            }
        }
        return tasks;
    }

    // 4. Liệt kê toàn bộ công việc
    public List<Task> listTasks() throws SQLException {
        return getTaskList("SELECT * FROM list_tasks()", null);
    }

    // 5. Tìm kiếm công việc theo tên
    public List<Task> searchTaskByName(String taskName) throws SQLException {
        return getTaskList("SELECT * FROM search_task_by_name(?)", taskName);
    }

    // 6. Thống kê công việc
    public void taskStatistics() throws SQLException {
        String sql = "SELECT * FROM task_statistics()";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            if (rs.next()) {
                int completed = rs.getInt("completed_count");
                int incompleted = rs.getInt("incompleted_count");
                int total = completed + incompleted;

                System.out.println("\n===== BÁO CÁO THỐNG KÊ =====");
                System.out.println("-> Tổng số công việc: " + total);
                System.out.println("-> Đã hoàn thành   : " + completed);
                System.out.println("-> Chưa hoàn thành : " + incompleted);
                if (total > 0) {
                    System.out.printf("-> Tỷ lệ hoàn thành: %.2f%%\n", ((double) completed / total) * 100);
                }
            }
        }
    }
}
