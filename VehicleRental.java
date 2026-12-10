
import java.util.Scanner;

interface Rentable {
    double calculateRent(int hours);
}

abstract class Vehicle implements Rentable {
    String vehicleName;
    double rate;

    Vehicle(String vehicleName, double rate) {
        this.vehicleName = vehicleName;
        this.rate = rate;
    }

    public void display() {
        System.out.println("Vehicle: " + vehicleName);
    }
}

class Car extends Vehicle {
    Car() {
        super("Car", 200);
    }

    public double calculateRent(int hours) {
        return hours * rate;
    }
}

class Bike extends Vehicle {
    Bike() {
        super("Bike", 80);
    }

    public double calculateRent(int hours) {
        return hours * rate;
    }
}

class Truck extends Vehicle {
    Truck() {
        super("Truck", 500);
    }

    public double calculateRent(int hours) {
        return hours * rate;
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.println("\n1. Car - Rs.200/hour");
        System.out.println("2. Bike - Rs.80/hour");
        System.out.println("3. Truck - Rs.500/hour");

        System.out.print("Select Vehicle: ");
        int choice = sc.nextInt();

        System.out.print("Enter Rental Hours: ");
        int hours = sc.nextInt();

        if (hours <= 0) {
            System.out.println("Invalid rental hours!");
            sc.close();
            return;
        }

        Vehicle vehicle;

        switch (choice) {
            case 1:
                vehicle = new Car();
                break;
            case 2:
                vehicle = new Bike();
                break;
            case 3:
                vehicle = new Truck();
                break;
            default:
                System.out.println("Invalid vehicle choice!");
                sc.close();
                return;
        }

        double rent = vehicle.calculateRent(hours);

        System.out.println("\n====== CUSTOMER INVOICE ======");
        System.out.println("Customer Name: " + name);
        vehicle.display();
        System.out.println("Rental Hours: " + hours);
        System.out.println("Rate Per Hour: Rs." +
                           (rent / hours));
        System.out.println("------------------------------");
        System.out.println("Total Rent: Rs." + rent);
        System.out.println("==============================");

        sc.close();
    }
}
