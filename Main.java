import java.util.Scanner;

public class Main {
    static GradeManager manager = new GradeManager();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        seedData();
        boolean running = true;
        while (running) {
            System.out.println("\n1.Add Student  2.Add Grade  3.View Report  4.Search Student  5.Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addStudent(); break;
                case "2": addGrade(); break;
                case "3": manager.printReport(); break;
                case "4": searchStudent(); break;
                case "5": running = false; System.out.println("Goodbye!"); break;
                default:  System.out.println("Invalid option."); break;
            }
        }
    }

    static void seedData() {
        String[] names = {"Alice Johnson", "Bob Smith", "Carol White", "David Lee", "Eva Martinez"};
        double[][] gradeData = {
            {88, 92, 85},
            {72, 68, 75},
            {95, 91, 97},
            {60, 65, 58},
            {83, 79, 88}
        };
        String[] subjects = {"Math", "Science", "English"};
        for (int i = 0; i < names.length; i++) {
            Student s = manager.addStudent(names[i]);
            for (int j = 0; j < subjects.length; j++) {
                s.addGrade(subjects[j], gradeData[i][j]);
            }
        }
        System.out.println("Demo data loaded. 5 students added.");
    }

    static void addStudent() {
        System.out.print("Student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) { System.out.println("Name cannot be empty."); return; }
        Student s = manager.addStudent(name);
        System.out.println("Added: " + s.getId() + " - " + s.getName());
    }

    static void addGrade() {
        System.out.print("Student ID (e.g. S001): ");
        String id = sc.nextLine().trim().toUpperCase();
        System.out.print("Subject: ");
        String subject = sc.nextLine().trim();
        System.out.print("Grade (0-100): ");
        try {
            double grade = Double.parseDouble(sc.nextLine().trim());
            boolean ok = manager.addGrade(id, subject, grade);
            System.out.println(ok ? "Grade added successfully." : "Student ID not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid grade: " + e.getMessage());
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim().toUpperCase();
        manager.findById(id).ifPresent(s -> {
            System.out.println("\n" + s);
            s.getGrades().forEach((sub, g) -> System.out.printf("  %-15s: %.1f%n", sub, g));
        });
        if (!manager.findById(id).isPresent()) {
            System.out.println("Student not found.");
        }
    }
}
