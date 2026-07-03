import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentGradeTracker {

    // Represents a single student and their recorded grades
    static class Student {
        private final String name;
        private final List<Double> grades = new ArrayList<>();

        Student(String name) {
            this.name = name;
        }

        void addGrade(double grade) {
            grades.add(grade);
        }

        double getAverage() {
            if (grades.isEmpty()) return 0.0;
            double sum = 0;
            for (double g : grades) sum += g;
            return sum / grades.size();
        }

        double getHighest() {
            double max = grades.get(0);
            for (double g : grades) if (g > max) max = g;
            return max;
        }

        double getLowest() {
            double min = grades.get(0);
            for (double g : grades) if (g < min) min = g;
            return min;
        }

        String getName() {
            return name;
        }

        List<Double> getGrades() {
            return grades;
        }
    }

    private final List<Student> students = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new StudentGradeTracker().run();
    }

    private void run() {
        System.out.println("=== Student Grade Tracker ===");
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    viewSummaryReport();
                    break;
                case "3":
                    viewClassStatistics();
                    break;
                case "4":
                    running = false;
                    System.out.println("Exiting. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\n1. Add Student & Grades");
        System.out.println("2. View Summary Report");
        System.out.println("3. View Class Statistics");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    private void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        Student student = new Student(name);

        System.out.print("How many grades will you enter? ");
        int count = readInt();

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter grade " + i + ": ");
            double grade = readDouble();
            student.addGrade(grade);
        }

        students.add(student);
        System.out.println("Student '" + name + "' added successfully.");
    }

    private void viewSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }

        System.out.println("\n--- Summary Report ---");
        System.out.printf("%-15s %-10s %-10s %-10s%n", "Name", "Average", "Highest", "Lowest");

        for (Student s : students) {
            System.out.printf("%-15s %-10.2f %-10.2f %-10.2f%n",
                    s.getName(), s.getAverage(), s.getHighest(), s.getLowest());
        }
    }

    private void viewClassStatistics() {
        if (students.isEmpty()) {
            System.out.println("No students recorded yet.");
            return;
        }

        double classHighest = Double.NEGATIVE_INFINITY;
        double classLowest = Double.POSITIVE_INFINITY;
        double totalOfAverages = 0;

        for (Student s : students) {
            classHighest = Math.max(classHighest, s.getHighest());
            classLowest = Math.min(classLowest, s.getLowest());
            totalOfAverages += s.getAverage();
        }

        double classAverage = totalOfAverages / students.size();

        System.out.println("\n--- Class Statistics ---");
        System.out.printf("Number of Students: %d%n", students.size());
        System.out.printf("Class Average: %.2f%n", classAverage);
        System.out.printf("Highest Grade Overall: %.2f%n", classHighest);
        System.out.printf("Lowest Grade Overall: %.2f%n", classLowest);
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid whole number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        return value;
    }

    private double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume leftover newline
        return value;
    }
}
