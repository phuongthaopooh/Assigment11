package O_Vehicle;

import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VehicleList list = new VehicleList();
        int choice;

        do {
            System.out.println("\n1. Add Car");
            System.out.println("2. Add Truck");
            System.out.println("3. Update Vehicle");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Find Vehicle");
            System.out.println("6. Display All");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    Car car = new Car();
                    car.addVehicle();
                    list.addVehicle(car);
                    break;

                case 2:
                    Struck truck = new Struck(); // đổi tên biến
                    truck.addVehicle();
                    list.addVehicle(truck);
                    break;

                case 3:
                    System.out.print("Enter ID to update: ");
                    String updateId = sc.nextLine();
                    list.updateVehicleById(updateId);
                        System.out.println("Vehicle not found!");
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    String idDelete = sc.nextLine();
                    list.deleteVehicleById(idDelete);
                        System.out.println("Vehicle not found!");
                    break;

                case 5:
                    System.out.print("Enter ID to find: ");
                    String idFind = sc.nextLine();
                    list.findVehicleById(idFind);
                    break;

                case 6:
                    list.displayAllVehicles();
                    break;

                case 0:
                    System.out.println("Exit program!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}