package org.example.bai2;

public class Task {
    private int id;
    private String taskName;
    private String status;

    public Task(int id, String taskName, String status) {
        this.id = id;
        this.taskName = taskName;
        this.status = status;
    }

    public int getId() { return id; }
    public String getTaskName() { return taskName; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Tên công việc: %-30s | Trạng thái: %s", id, taskName, status);
    }
}
