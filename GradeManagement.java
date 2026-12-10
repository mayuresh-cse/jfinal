
import java.util.*;

class Student {
    int rollNo;
    String name;
    int[] marks;
    int total;
    double average;
    String grade;

    Student(int rollNo, String name, int[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;

        for (int mark : marks) {
            total += mark;
        }

        average = (double) total / marks.length;

        if (average >= 90)
            grade = "A";
        else if (average >= 75)
            grade = "B";
        else if (average >= 60)
            grade = "C";
        else if (average >= 40)
            grade = "D";
        else
            grade = "F";
    }

    void display() {
        System.out.printf("%-10d %-15s %-10d %-10.2f %-5s%n",
                rollNo, name, total, average, grade);
    }
}

public class GradeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            int[] marks = new int[subjects];

            for (int j = 0; j < subjects; j++) {
                System.out.print("Enter marks for Subject " +
                                 (j + 1) + ": ");
                marks[j] = sc.nextInt();
            }

            students.add(new Student(roll, name, marks));
        }

        students.sort((a, b) ->
                Double.compare(b.average, a.average));

        System.out.println("\n--- RANKED STUDENT LIST ---");
        System.out.printf("%-10s %-15s %-10s %-10s %-5s%n",
                "Roll No", "Name", "Total", "Average", "Grade");

        int rank = 1;

        for (Student s : students) {
            System.out.print("Rank " + rank++ + ": ");
            s.display();
        }

        sc.close();
    }
}
