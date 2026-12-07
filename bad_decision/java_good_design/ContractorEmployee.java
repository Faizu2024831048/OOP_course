package java_good_design;

public class ContractorEmployee extends Employee {

    private static final double TAX_RATE = 0.08;

    private final double dailyRate;
    private final int daysWorked;

    public ContractorEmployee(String name, double dailyRate, int daysWorked) {
        this(name, dailyRate, daysWorked, DEFAULT_RATING);
    }

    public ContractorEmployee(String name, double dailyRate, int daysWorked, int performanceRating) {
        super(name, performanceRating);
        if (dailyRate < 0 || daysWorked < 0) {
            throw new IllegalArgumentException("Daily rate and days worked must not be negative");
        }
        this.dailyRate = dailyRate;
        this.daysWorked = daysWorked;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public int getDaysWorked() {
        return daysWorked;
    }

    @Override
    public String getType() {
        return "Contractor";
    }

    @Override
    public double calculateMonthlySalary() {
        return dailyRate * daysWorked;
    }

    @Override
    public double calculateTax() {
        return calculateMonthlySalary() * TAX_RATE;
    }

    @Override
    public double calculateBonus() {
        return 0.0;
    }
}
