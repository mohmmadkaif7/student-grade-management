import java.util.*;
import java.util.stream.Collectors;

public class GradeManager {
    private Map<String, Student> students = new LinkedHashMap<>();
    private int idCounter = 1;

    public Student addStudent(String name) {
        String id = String.format("S%03d", idCounter++);
        Student s = new Student(id, name);
        students.put(id, s);
        return s;
    }

    public boolean addGrade(String id, String subject, double grade) {
        Student s = students.get(id);
        if (s == null) return false;
        s.addGrade(subject, grade);
        return true;
    }

    public Optional<Student> findById(String id) {
        return Optional.ofNullable(students.get(id));
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public List<Student> getTopPerformers(int n) {
        return students.values().stream()
                .sorted(Comparator.comparingDouble(Student::getAverage).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public Map<String, Double> getSubjectAverages() {
        Map<String, List<Double>> subjectGrades = new HashMap<>();
        for (Student s : students.values()) {
            s.getGrades().forEach((subject, grade) ->
                subjectGrades.computeIfAbsent(subject, k -> new ArrayList<>()).add(grade));
        }
        Map<String, Double> averages = new LinkedHashMap<>();
        subjectGrades.forEach((subject, grades) ->
            averages.put(subject, grades.stream().mapToDouble(Double::doubleValue).average().orElse(0)));
        return averages;
    }

    public void printReport() {
        System.out.println("\n========== STUDENT GRADE REPORT ==========");
        if (students.isEmpty()) { System.out.println("No students found."); return; }
        students.values().forEach(System.out::println);
        System.out.println("\n--- Subject Averages ---");
        getSubjectAverages().forEach((s, avg) ->
            System.out.printf("  %-15s: %.2f%n", s, avg));
        System.out.println("\n--- Top 3 Performers ---");
        getTopPerformers(3).forEach(s ->
            System.out.println("  " + s));
        System.out.println("==========================================\n");
    }
}
