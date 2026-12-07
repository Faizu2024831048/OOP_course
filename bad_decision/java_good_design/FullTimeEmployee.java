package java_good_design;

public class FullTimeEmployee extends Employee {

    private static final double MONTHS_PER_YEAR      = 12.0;
    private static final double HIGH_BRACKET_LIMIT   = 4000.0;
    private static final double HIGH_TAX_RATE        = 0.20;
    private static final double LOW_TAX_RATE         = 0.10;
    private static final double BONUS_RATE           = 0.10;

    private final double annualSalary;

    public FullTimeEmployee(String name, double annualSalary) {
        this(name, annualSalary, DEFAULT_RATING);
    }

    public FullTimeEmployee(String name, double annualSalary, int performanceRating) {
        super(name, performanceRating);
        if (annualSalary < 0) {
            throw new IllegalArgumentException("Annual salary must not be negative");
        }
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    @Override
    public String getType() {
        return "Full-time";
    }

    @Override
    public double calculateMonthlySalary() {
        return annualSalary / MONTHS_PER_YEAR;
    }

    @Override
    public double calculateTax() {
        double salary = calculateMonthlySalary();
        double rate = salary > HIGH_BRACKET_LIMIT ? HIGH_TAX_RATE : LOW_TAX_RATE;
        return salary * rate;
    }

    @Override
    public double calculateBonus() {
        return applyRating(calculateMonthlySalary() * BONUS_RATE);
    }
}
