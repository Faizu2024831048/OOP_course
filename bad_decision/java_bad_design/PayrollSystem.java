package java_bad_design;

public class PayrollSystem {

    public static String[] employeeNames = new String[10];
    public static String[] employeeTypes= new String[10];
    public static double[] rateOrSalary= new double[10];
    public static int[]workUnits= new int[10];
    public static int[]performanceRating = new int[10];
    public static int employeeCount= 0;

    public static void addEmployee(String name, String type,double rate, int units, int rating) {
        employeeNames[employeeCount]= name;
        employeeTypes[employeeCount]= type;
        rateOrSalary[employeeCount]= rate;
        workUnits[employeeCount]= units;
        performanceRating[employeeCount] = rating;
        employeeCount++;
    }

    public static double calculateMonthlySalary(int i) {
        if (employeeTypes[i].equals("FULLTIME")) {
            return rateOrSalary[i] / 12.0;
        } else if (employeeTypes[i].equals("PARTTIME")) {
            return rateOrSalary[i] * workUnits[i];
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            return rateOrSalary[i] * workUnits[i];
        }
        return 0;
    }

    public static double calculateTax(int i) {
        double salary = calculateMonthlySalary(i);
        if (employeeTypes[i].equals("FULLTIME")) {
            if (salary > 4000) {
                return salary * 0.20;
            } else {
                return salary * 0.10;
            }
        } else if (employeeTypes[i].equals("PARTTIME")) {
            return salary * 0.05;
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            return salary * 0.08;
        }
        return 0;
    }

    public static double calculateBonus(int i) {
        double salary = calculateMonthlySalary(i);
        double ratingMultiplier = performanceRating[i] / 3.0;
        if (employeeTypes[i].equals("FULLTIME")) {
            return salary * 0.10 * ratingMultiplier;
        } else if (employeeTypes[i].equals("PARTTIME")) {
            return salary * 0.05 * ratingMultiplier;
        } else if (employeeTypes[i].equals("CONTRACTOR")) {
            return 0;
        }
        return 0;
    }

    public static double calculateNetPay(int i) {
        return calculateMonthlySalary(i)
             - calculateTax(i)
             + calculateBonus(i);
    }

    public static void printReport() {
        System.out.println("========================================");
        System.out.println("          MONTHLY PAYROLL REPORT        ");
        System.out.println("========================================");

        for (int i = 0; i < employeeCount; i++) {
            System.out.println("Name   : " + employeeNames[i]);
            System.out.println("Type   : " + employeeTypes[i]);
            System.out.println("Rating : " + performanceRating[i]);
            System.out.printf( "Salary : %.2f%n", calculateMonthlySalary(i));
            System.out.printf( "Tax    : %.2f%n", calculateTax(i));
            System.out.printf( "Bonus  : %.2f%n", calculateBonus(i));
            System.out.printf( "Net Pay: %.2f%n", calculateNetPay(i));
            System.out.println("----------------------------------------");
        }

        double totalCost = 0;
        for (int i = 0; i < employeeCount; i++) {
            totalCost += calculateNetPay(i);
        }
        System.out.printf("Total Monthly Payroll Cost: %.2f%n", totalCost);
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        addEmployee("Alice Johnson",  "FULLTIME",   72000, 0,  5);
        addEmployee("Carol White",    "FULLTIME",   54000, 0,  3);
        addEmployee("Bob Smith",      "PARTTIME",   25.0,  80, 4);
        addEmployee("David Lee",      "PARTTIME",   18.0,  60, 2);
        addEmployee("Eve Torres",     "CONTRACTOR", 350.0, 20, 3);

        printReport();
    }
}
