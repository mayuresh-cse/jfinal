
import java.util.Scanner;

public class MarksAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int m = sc.nextInt();

        int[][] marks = new int[n][m];

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            for (int j = 0; j < m; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n--- STUDENT MARKS REPORT ---");

        for (int i = 0; i < n; i++) {
            int total = 0;
            int highest = 0;
            int lowest = 100;
            boolean pass = true;

            for (int j = 0; j < m; j++) {
                total += marks[i][j];

                if (marks[i][j] > highest)
                    highest = marks[i][j];

                if (marks[i][j] < lowest)
                    lowest = marks[i][j];

                if (marks[i][j] < 35)
                    pass = false;
            }

            double average = (double) total / m;

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Total: " + total);
            System.out.println("Average: " + average);
            System.out.println("Highest Mark: " + highest);
            System.out.println("Lowest Mark: " + lowest);
            System.out.println("Result: " +
                               (pass ? "PASS" : "FAIL"));
        }

        sc.close();
    }
}
