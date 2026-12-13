import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class VehicleRentalSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        List<Vehicle> rentedVehicles = new ArrayList<>();
        int choice = 0;

        do {

            System.out.println("\n Vehicle Rental System");
            System.out.println("1. Rent a Car");
            System.out.println("2. Rent a Bike");
            System.out.println("3. Rent a Truck");
            System.out.println("4. View Rented Vehicles");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {

                choice = input.nextInt();
                input.nextLine();

                switch (choice) {
                    case 1:

                        System.out.print("Enter Car Model: ");
                        String model = input.nextLine();
                        System.out.print("Enter Rental Days: ");
                        int days = checkPositive(input.nextInt());
                        Vehicle car = new Car(model, days);
                        rentedVehicles.add(car);
                        System.out.println("\n Rental Details:");
                        car.displayDetails();
                        break;

                    case 2:
                        System.out.print("Enter Bike Brand: ");
                        String brand = input.nextLine();
                        System.out.print("Enter Rental Hours: ");
                        int hours = checkPositive(input.nextInt());
                        Vehicle bike = new Bike(brand, hours);
                        rentedVehicles.add(bike);
                        System.out.println("\n Rental Details:");
                        bike.displayDetails();
                        break;

                    case 3:
                        System.out.print("Enter Truck Type: ");
                        String type = input.nextLine();
                        System.out.print("Enter Rental Weeks: ");
                        int weeks = checkPositive(input.nextInt());
                        Vehicle truck = new Truck(type, weeks);
                        rentedVehicles.add(truck);
                        System.out.println("\n Rental Details:");
                        truck.displayDetails();
                        break;

                    case 4:
                        if (rentedVehicles.isEmpty()) {
                            System.out.println("No vehicles rented yet.");
                        } else {
                            System.out.println("Rented Vehicles:");
                            for (Vehicle v : rentedVehicles) {
                                v.displayDetails();
                                System.out.println();
                            }
                        }
                        break;

                    case 5:
                        System.out.println("Thank you for using the Vehicle Rental System!");
                        break;

                    default:
                        System.out.println("Invalid choice, try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: please enter a number");
                input.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 5);
    }

    public static int checkPositive(int value) throws IllegalArgumentException {
        if (value <= 0) {
            throw new IllegalArgumentException("Value must be greater than 0");
        }
        return value;
    }
}