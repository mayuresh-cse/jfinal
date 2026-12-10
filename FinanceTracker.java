
import java.util.Scanner;

public class FinanceTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] categories = {
            "Food", "Travel", "Shopping", "Other"
        };

        double[][] expenses = new double[30][4];
        int days;

        System.out.print("Enter number of days: ");
        days = sc.nextInt();

        int choice;

        do {
            System.out.println("\n--- PERSONAL FINANCE TRACKER ---");
            System.out.println("1. Add Expenses");
            System.out.println("2. Category-wise Total");
            System.out.println("3. Highest Expense Day");
            System.out.println("4. Lowest Expense Day");
            System.out.println("5. Display All Expenses");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < days; i++) {
                        System.out.println("Day " + (i + 1));

                        for (int j = 0; j < 4; j++) {
                            System.out.print(categories[j] + ": ");
                            expenses[i][j] = sc.nextDouble();
                        }
                    }
                    break;

                case 2:
                    for (int j = 0; j < 4; j++) {
                        double total = 0;

                        for (int i = 0; i < days; i++) {
                            total += expenses[i][j];
                        }

                        System.out.println(categories[j] +
                                           " Total: " + total);
                    }
                    break;

                case 3:
                    double max = -1;
                    int maxDay = 0;

                    for (int i = 0; i < days; i++) {
                        double total = 0;
                        for (int j = 0; j < 4; j++) {
                            total += expenses[i][j];
                        }

                        if (total > max) {
                            max = total;
                            maxDay = i + 1;
                        }
                    }

                    System.out.println("Highest Expense Day: " +
                                       maxDay + " Amount: " + max);
                    break;

                case 4:
                    double min = Double.MAX_VALUE;
                    int minDay = 0;

                    for (int i = 0; i < days; i++) {
                        double total = 0;
                        for (int j = 0; j < 4; j++) {
                            total += expenses[i][j];
                        }

                        if (total < min) {
                            min = total;
                            minDay = i + 1;
                        }
                    }

                    System.out.println("Lowest Expense Day: " +
                                       minDay + " Amount: " + min);
                    break;

                case 5:
                    for (int i = 0; i < days; i++) {
                        double total = 0;

                        for (int j = 0; j < 4; j++) {
                            System.out.print(categories[j] + ": " +
                                             expenses[i][j] + "  ");
                            total += expenses[i][j];
                        }

                        System.out.println(" Total: " + total);
                    }
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
