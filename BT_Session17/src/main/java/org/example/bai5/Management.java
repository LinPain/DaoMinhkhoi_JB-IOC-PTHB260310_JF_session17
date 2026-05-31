package org.example.bai5;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Management {
    private static final String URL = "jdbc:postgresql://localhost:5432/company_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "your_password";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // --- HÀM KIỂM TRA BỔ TRỢ ---
    private boolean checkExists(String sql, Object param) throws SQLException {
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setObject(1, param);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    public boolean isEmployeeNameExists(String name) throws SQLException {
        return checkExists("SELECT COUNT(*) FROM employees WHERE name = ?", name);
    }

    public boolean isProjectNameExists(String name) throws SQLException {
        return checkExists("SELECT COUNT(*) FROM projects WHERE name = ?", name);
    }

    public boolean isEmployeeIdExists(int id) throws SQLException {
        return checkExists("SELECT COUNT(*) FROM employees WHERE id = ?", id);
    }

    public boolean isProjectIdExists(int id) throws SQLException {
        return checkExists("SELECT COUNT(*) FROM projects WHERE id = ?", id);
    }

    // --- CHỨC NĂNG CHÍNH ---

    // 1. Thêm nhân viên mới
    public void addEmployee(Employee employee) throws SQLException {
        if (isEmployeeNameExists(employee.getName())) {
            throw new IllegalArgumentException("❌ Lỗi: Tên nhân viên '" + employee.getName() + "' đã tồn tại!");
        }
        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, employee.getName());
            pstmt.setString(2, employee.getDepartment());
            pstmt.setDouble(3, employee.getSalary());
            pstmt.executeUpdate();
            System.out.println("🎉 Thêm nhân viên thành công!");
        }
    }

    // 2. Thêm dự án mới
    public void addProject(Project project) throws SQLException {
        if (isProjectNameExists(project.getName())) {
            throw new IllegalArgumentException("❌ Lỗi: Tên dự án '" + project.getName() + "' đã tồn tại!");
        }
        String sql = "INSERT INTO projects (name, budget) VALUES (?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, project.getName());
            pstmt.setDouble(2, project.getBudget());
            pstmt.executeUpdate();
            System.out.println("🎉 Thêm dự án mới thành công!");
        }
    }

    // 3. Gán nhân viên vào dự án
    public void assignEmployeeToProject(int employeeId, int projectId, String role) throws SQLException {
        if (!isEmployeeIdExists(employeeId)) {
            throw new IllegalArgumentException("❌ Lỗi: Mã nhân viên (ID: " + employeeId + ") không tồn tại.");
        }
        if (!isProjectIdExists(projectId)) {
            throw new IllegalArgumentException("❌ Lỗi: Mã dự án (ID: " + projectId + ") không tồn tại.");
        }

        String sql = "INSERT INTO assignments (employee_id, project_id, role) VALUES (?, ?, ?)" +
                " ON CONFLICT (employee_id, project_id) DO UPDATE SET role = EXCLUDED.role";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, employeeId);
            pstmt.setInt(2, projectId);
            pstmt.setString(3, role);
            pstmt.executeUpdate();
            System.out.println("🎉 Phân công nhân viên vào dự án thành công!");
        }
    }

    // 4. Cập nhật lương nhân viên
    public void updateEmployeeSalary(int employeeId, double newSalary) throws SQLException {
        if (!isEmployeeIdExists(employeeId)) {
            throw new IllegalArgumentException("❌ Lỗi: Không tìm thấy nhân viên có ID: " + employeeId);
        }
        String sql = "UPDATE employees SET salary = ? WHERE id = ?";
        try (Connection conn = getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, newSalary);
            pstmt.setInt(2, employeeId);
            pstmt.executeUpdate();
            System.out.println("🎉 Cập nhật lương nhân viên thành công!");
        }
    }

    // 5. Liệt kê nhân viên và các dự án họ tham gia (Thực hiện cú pháp SONG JOIN song song)
    public List<Assignment> listEmployeesAndProjects() throws SQLException {
        List<Assignment> list = new ArrayList<>();
        String sql = "SELECT e.name AS emp_name, p.name AS proj_name, a.role " +
                "FROM assignments a " +
                "JOIN employees e ON a.employee_id = e.id " +
                "JOIN projects p ON a.project_id = p.id " +
                "ORDER BY e.name ASC";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                list.add(new Assignment(
                        rs.getString("emp_name"),
                        rs.getString("proj_name"),
                        rs.getString("role")
                ));
            }
        }
        return list;
    }
}
