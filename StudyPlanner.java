
import java.util.*;
import java.time.LocalDate;

public class StudyPlanner {

    private ArrayList<Subject> subjects = new ArrayList<>();

    // Add a new subject
    public void addSubject(String name, LocalDate date) {
        subjects.add(new Subject(name, date));
        System.out.println("Subject added successfully!");
    }

    // Display all subjects
    public void displaySubjects() {

        if (subjects.isEmpty()) {
            System.out.println("No subjects available.");
            return;
        }

        System.out.println("\n---------- SUBJECT LIST ----------");
        System.out.printf("%-20s %-15s %-15s %-10s%n",
                "Subject", "Exam Date", "Days Left", "Progress");

        for (Subject s : subjects) {
            System.out.println(s);
        }
    }

    // Generate daily study plan
    public void generatePlan(int totalHours) {

        if (subjects.isEmpty()) {
            System.out.println("Please add subjects first.");
            return;
        }

        ArrayList<Subject> upcoming = new ArrayList<>();

        for (Subject s : subjects) {
            if (s.getDaysRemaining() >= 0) {
                upcoming.add(s);
            }
        }

        if (upcoming.isEmpty()) {
            System.out.println("No upcoming exams!");
            return;
        }

        // Sort by nearest exam first
        upcoming.sort(
            Comparator.comparingLong(Subject::getDaysRemaining)
        );

        int totalPriority = 0;

        for (Subject s : upcoming) {
            totalPriority += s.getPriority();
        }

        System.out.println("\n========== YOUR DAILY STUDY PLAN ==========");

        for (Subject s : upcoming) {

            double allocatedHours =
                (double) s.getPriority() / totalPriority * totalHours;

            System.out.printf(
                "%-20s : %.2f hours | Exam in %d days%n",
                s.getName(),
                allocatedHours,
                s.getDaysRemaining()
            );
        }

        System.out.println("-------------------------------------------");
        System.out.println("Total Study Time: " + totalHours + " hours");
    }

    // Update preparation progress
    public void updateProgress(String name, int progress) {

        for (Subject s : subjects) {

            if (s.getName().equalsIgnoreCase(name)) {
                s.setPreparation(progress);
                System.out.println("Progress updated!");
                return;
            }
        }

        System.out.println("Subject not found.");
    }

    // Delete subject
    public void deleteSubject(String name) {

        boolean removed = subjects.removeIf(
            s -> s.getName().equalsIgnoreCase(name)
        );

        if (removed) {
            System.out.println("Subject deleted successfully!");
        } else {
            System.out.println("Subject not found.");
        }
    }
}
