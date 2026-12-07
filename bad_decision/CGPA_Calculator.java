public class CGPA_Calculator {

    public static void main(String[] args) {
        String[] students = {"Rahim", "Karim", "Fatema", "Nusrat", "Tanvir"};
        String[] subjects = {"Math", "Physics", "Chemistry", "English", "Programming"};
        double[] credits = {3.0, 3.0, 2.0, 1.5, 4.0};

        double[][] gradePoints = {
                {4.00, 3.75, 3.50, 3.25, 4.00},
                {3.00, 3.25, 2.75, 3.50, 3.00},
                {3.75, 4.00, 4.00, 3.75, 3.50},
                {2.50, 3.00, 3.25, 4.00, 2.75},
                {3.50, 2.75, 3.00, 3.00, 3.75}
        };

        double totalCredits = 0;
        for (int j = 0; j < credits.length; j++) {
            totalCredits += credits[j];
        }

        System.out.printf("%-10s", "Student");
        for (int j = 0; j < subjects.length; j++) {
            System.out.printf("%-18s", subjects[j] + "(" + credits[j] + ")");
        }
        System.out.printf("%s%n", "CGPA");

        for (int i = 0; i < students.length; i++) {
            double weightedSum = 0;
            System.out.printf("%-10s", students[i]);
            for (int j = 0; j < subjects.length; j++) {
                weightedSum += gradePoints[i][j] * credits[j];
                System.out.printf("%-18.2f", gradePoints[i][j]);
            }
            double cgpa = weightedSum / totalCredits;
            System.out.printf("%.2f%n", cgpa);
        }
    }
}
