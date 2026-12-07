package java_good_design;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PayrollProcessor {

    private static final String LINE = "========================================";
    private static final String DIVIDER = "----------------------------------------";

    private final String title;
    private final List<Employee> employees = new ArrayList<>();

    public PayrollProcessor(String title) {
        this.title = title;
    }

    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee must not be null");
        }
        employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(employees);
    }

    public double calculateTotalPayrollCost() {
        double total = 0;
        for (Employee e : employees) {
            total += e.calculateNetPay();
        }
        return total;
    }

    public void printReport() {
        System.out.println(LINE);
        System.out.printf("%s%n", center(title));
        System.out.println(LINE);

        for (Employee e : employees) {
            System.out.println("Name   : " + e.getName());
            System.out.println("Type   : " + e.getType());
            System.out.println("Rating : " + e.getPerformanceRating());
            System.out.printf( "Salary : %.2f%n", e.calculateMonthlySalary());
            System.out.printf( "Tax    : %.2f%n", e.calculateTax());
            System.out.printf( "Bonus  : %.2f%n", e.calculateBonus());
            System.out.printf( "Net Pay: %.2f%n", e.calculateNetPay());
            System.out.println(DIVIDER);
        }

        System.out.printf("Total Monthly Payroll Cost: %.2f%n", calculateTotalPayrollCost());
        System.out.println(LINE);
    }

    private static String center(String text) {
        int pad = Math.max(0, (LINE.length() - text.length()) / 2);
        return " ".repeat(pad) + text;
    }
}
