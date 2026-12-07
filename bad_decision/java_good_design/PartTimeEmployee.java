package java_good_design;

public class PartTimeEmployee extends Employee {

    private static final double TAX_RATE   = 0.05;
    private static final double BONUS_RATE = 0.05;

    private final double hourlyRate;
    private final int hoursWorked;

    public PartTimeEmployee(String name, double hourlyRate, int hoursWorked) {
        this(name, hourlyRate, hoursWorked, DEFAULT_RATING);
    }

    public PartTimeEmployee(String name, double hourlyRate, int hoursWorked, int performanceRating) {
        super(name, performanceRating);
        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Hourly rate and hours worked must not be negative");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public String getType() {
        return "Part-time";
    }

    @Override
    public double calculateMonthlySalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double calculateTax() {
        return calculateMonthlySalary() * TAX_RATE;
    }

    @Override
    public double calculateBonus() {
        return applyRating(calculateMonthlySalary() * BONUS_RATE);
    }
}
