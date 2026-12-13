
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Subject {
    private String name;
    private LocalDate examDate;
    private int preparation;

    public Subject(String name, LocalDate examDate) {
        this.name = name;
        this.examDate = examDate;
        this.preparation = 0;
    }

    public String getName() {
        return name;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public int getPreparation() {
        return preparation;
    }

    public void setPreparation(int preparation) {
        if (preparation >= 0 && preparation <= 100) {
            this.preparation = preparation;
        }
    }

    public long getDaysRemaining() {
        return ChronoUnit.DAYS.between(
            LocalDate.now(), examDate
        );
    }

    public int getPriority() {
        long days = getDaysRemaining();

        if (days <= 2) return 5;
        if (days <= 5) return 4;
        if (days <= 10) return 3;
        if (days <= 20) return 2;
        return 1;
    }

    @Override
    public String toString() {
        return String.format(
            "%-20s %-15s %-15d %-10d%%",
            name, examDate, getDaysRemaining(), preparation
        );
    }
}
