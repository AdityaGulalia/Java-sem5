import java.util.Objects;
import java.util.Optional;

class Result<T extends Number> {
    private final T marks;
    private final double maximumMarks;
    private final double passingPercentage;

    public Result(T marks, double maximumMarks,
                  double passingPercentage) {
        this.marks = Objects.requireNonNull(
                marks, "Marks cannot be null");

        if (maximumMarks <= 0) {
            throw new IllegalArgumentException(
                    "Maximum marks must be positive");
        }

        if (passingPercentage < 0 || passingPercentage > 100) {
            throw new IllegalArgumentException(
                    "Passing percentage must be between 0 and 100");
        }

        this.maximumMarks = maximumMarks;
        this.passingPercentage = passingPercentage;
    }

    public double getPercentage() {
        return marks.doubleValue() / maximumMarks * 100.0;
    }

    public boolean hasPassed() {
        return getPercentage() >= passingPercentage;
    }

    public void displayResult() {
        Optional.ofNullable(marks).ifPresent(value -> {
            System.out.println("Marks: " + value);
            System.out.println("Percentage: "
                    + getPercentage() + "%");
            System.out.println("Result: "
                    + (hasPassed() ? "PASS" : "FAIL"));
        });
    }
}

public class StudentResult {
    public static void main(String[] args) {
        Result<Integer> student1 =
                new Result<>(85, 100, 40);

        Result<Double> student2 =
                new Result<>(32.5, 50, 40);

        System.out.println("Student 1:");
        student1.displayResult();

        System.out.println("\nStudent 2:");
        student2.displayResult();
    }
}