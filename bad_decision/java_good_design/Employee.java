package java_good_design;

public abstract class Employee {

    public static final int MIN_RATING     = 1;
    public static final int MAX_RATING     = 5;
    public static final int DEFAULT_RATING = 3;
    private static final double RATING_BASELINE = 3.0;

    private final String name;
    private int performanceRating;

    protected Employee(String name, int performanceRating) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name must not be empty");
        }
        this.name = name;
        this.performanceRating = validateRating(performanceRating);
    }

    public String getName() {
        return name;
    }

    public int getPerformanceRating() {
        return performanceRating;
    }

    public void setPerformanceRating(int rating) {
        this.performanceRating = validateRating(rating);
    }

    private static int validateRating(int rating) {
        if (rating < MIN_RATING || rating > MAX_RATING) {
            throw new IllegalArgumentException(
                    "Rating must be between " + MIN_RATING + " and " + MAX_RATING + ", got " + rating);
        }
        return rating;
    }

    public abstract String getType();

    public abstract double calculateMonthlySalary();

    public abstract double calculateTax();

    public abstract double calculateBonus();

    public final double calculateNetPay() {
        return calculateMonthlySalary() - calculateTax() + calculateBonus();
    }

    protected final double applyRating(double baseBonus) {
        return baseBonus * (performanceRating / RATING_BASELINE);
    }
}
