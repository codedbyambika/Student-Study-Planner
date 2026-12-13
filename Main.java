
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudyPlanner planner = new StudyPlanner();

        while (true) {

            System.out.println("\n================================");
            System.out.println("       STUDENT STUDY PLANNER");
            System.out.println("================================");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Generate Daily Study Plan");
            System.out.println("4. Update Preparation Progress");
            System.out.println("5. Delete Subject");
            System.out.println("6. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid menu option.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter subject name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Subject name cannot be empty.");
                        break;
                    }

                    try {
                        System.out.print("Enter exam date (YYYY-MM-DD): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());

                        if (date.isBefore(LocalDate.now())) {
                            System.out.println("Exam date cannot be in the past.");
                            break;
                        }

                        planner.addSubject(name, date);

                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format.");
                    }
                    break;

                case 2:
                    planner.displaySubjects();
                    break;

                case 3:
                    System.out.print("Enter available study hours: ");

                    try {
                        int hours = Integer.parseInt(sc.nextLine());

                        if (hours <= 0) {
                            System.out.println("Enter positive study hours.");
                        } else {
                            planner.generatePlan(hours);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Enter a valid number.");
                    }
                    break;

                case 4:
                    System.out.print("Enter subject name: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter preparation percentage: ");

                    try {
                        int progress = Integer.parseInt(sc.nextLine());

                        if (progress < 0 || progress > 100) {
                            System.out.println("Enter percentage between 0 and 100.");
                        } else {
                            planner.updateProgress(subject, progress);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid percentage.");
                    }
                    break;

                case 5:
                    System.out.print("Enter subject to delete: ");
                    planner.deleteSubject(sc.nextLine());
                    break;

                case 6:
                    System.out.println("Thank you for using Study Planner!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
