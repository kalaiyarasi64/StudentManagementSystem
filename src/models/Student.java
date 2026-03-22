package models;

import java.util.HashMap;
import java.util.Map;

/**
 * Student Model
 * Author: Kalaiyarasi T
 */
public class Student {
    private String id;
    private String name;
    private Map<String, Integer> marks;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.marks = new HashMap<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Map<String, Integer> getMarks() { return marks; }

    public void addMark(String subject, int mark) { marks.put(subject, mark); }
    public void updateMark(String subject, int mark) { marks.put(subject, mark); }

    public double calculateAverage() {
        if (marks.isEmpty()) return 0;
        int total = 0;
        for (int m : marks.values()) total += m;
        return (double) total / marks.size();
    }
}