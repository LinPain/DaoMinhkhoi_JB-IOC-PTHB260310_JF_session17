package org.example.bai5;

public class Assignment {
    private int employeeId;
    private int projectId;
    private String role;

    // Các thuộc tính bổ trợ để hiển thị báo cáo dễ nhìn hơn
    private String employeeName;
    private String projectName;

    public Assignment(int employeeId, int projectId, String role) {
        this.employeeId = employeeId;
        this.projectId = projectId;
        this.role = role;
    }

    public Assignment(String employeeName, String projectName, String role) {
        this.employeeName = employeeName;
        this.projectName = projectName;
        this.role = role;
    }

    public int getEmployeeId() { return employeeId; }
    public int getProjectId() { return projectId; }
    public String getRole() { return role; }

    @Override
    public String toString() {
        return String.format("Nhân viên: %-20s -> Dự án: %-25s | Vai trò: %s", employeeName, projectName, role);
    }
}
