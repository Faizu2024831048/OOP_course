package java_good_design;

public class Main {

    public static void main(String[] args) {
        PayrollProcessor baseline = new PayrollProcessor("BASELINE (ORIGINAL VALUES)");
        baseline.addEmployee(new FullTimeEmployee("Alice Johnson", 72000));
        baseline.addEmployee(new FullTimeEmployee("Carol White",   54000));
        baseline.addEmployee(new PartTimeEmployee("Bob Smith",     25.0, 80));
        baseline.addEmployee(new PartTimeEmployee("David Lee",     18.0, 60));
        baseline.printReport();

        System.out.println();

        PayrollProcessor rated = new PayrollProcessor("MONTHLY PAYROLL REPORT");
        rated.addEmployee(new FullTimeEmployee  ("Alice Johnson", 72000,     5));
        rated.addEmployee(new FullTimeEmployee  ("Carol White",   54000,     3));
        rated.addEmployee(new PartTimeEmployee  ("Bob Smith",     25.0,  80, 4));
        rated.addEmployee(new PartTimeEmployee  ("David Lee",     18.0,  60, 2));
        rated.addEmployee(new ContractorEmployee("Eve Torres",    350.0, 20));
        rated.printReport();
    }
}
