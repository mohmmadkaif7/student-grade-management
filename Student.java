import java.util.LinkedHashMap;
import java.util.Map;

public class Student {
    private String id;
    private String name;
    private Map<String, Double> grades;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new LinkedHashMap<>();
    }

    public void addGrade(String subject, double grade) {
        if (grade < 0 || grade > 100)
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        grades.put(subject, grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0;
        return grades.values().stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }

    public String getLetterGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }

    public String getId()   { return id; }
    public String getName() { return name; }
    public Map<String, Double> getGrades() { return grades; }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %-20s | Avg: %5.2f | Grade: %s",
                id, name, getAverage(), getLetterGrade());
    }
}
