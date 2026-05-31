package org.example.bai6;

public class Course {
    private int id;
    private String title;
    private int credits;

    public Course(String title, int credits) {
        this.title = title;
        this.credits = credits;
    }

    public Course(int id, String title, int credits) {
        this.id = id;
        this.title = title;
        this.credits = credits;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Khóa học: %-25s | Tín chỉ: %d", id, title, credits);
    }
}
