
import java.io.*;
import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class HospitalManager {

    static void validateAge(int age)
            throws InvalidAgeException {
        if (age <= 0 || age > 120) {
            throw new InvalidAgeException(
                    "Invalid patient age!");
        }
    }

    static void addPatient(Scanner sc) {
        try {
            System.out.print("Enter Patient ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Patient Age: ");
            int age = Integer.parseInt(sc.nextLine());

            validateAge(age);

            System.out.print("Enter Disease: ");
            String disease = sc.nextLine();

            try (FileWriter fw =
                    new FileWriter("patients.txt", true);
                 BufferedWriter bw =
                    new BufferedWriter(fw)) {

                bw.write(id + "," + name + "," +
                         age + "," + disease);
                bw.newLine();
            }

            System.out.println("Patient record saved!");

        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Enter valid numeric values!");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }

    static void displayPatients() {
        try (BufferedReader br = new BufferedReader(
                new FileReader("patients.txt"))) {

            String line;

            System.out.println("\n--- PATIENT RECORDS ---");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (FileNotFoundException e) {
            System.out.println("No patient records found.");
        } catch (IOException e) {
            System.out.println("Error reading file!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Patient");
            System.out.println("2. Display Patients");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addPatient(sc);
                    break;

                case 2:
                    displayPatients();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}
