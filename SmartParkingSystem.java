
import java.util.Scanner;

// Vehicle Class
class Vehicle {
    private String vehicleNumber;

    public Vehicle(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }
}

// Parking System Class
class ParkingSystem {

    private Vehicle[] parkingSlots;
    private int totalSlots;

    public ParkingSystem(int totalSlots) {
        this.totalSlots = totalSlots;
        parkingSlots = new Vehicle[totalSlots];
    }

    public void parkVehicle(String vehicleNumber) {

        // Check duplicate vehicle
        for (int i = 0; i < totalSlots; i++) {
            if (parkingSlots[i] != null &&
                    parkingSlots[i].getVehicleNumber().equals(vehicleNumber)) {

                System.out.println("Vehicle Already Parked!");
                return;
            }
        }

        for (int i = 0; i < totalSlots; i++) {

            if (parkingSlots[i] == null) {
                parkingSlots[i] = new Vehicle(vehicleNumber);

                System.out.println("Vehicle Parked at Slot "
                        + (i + 1));
                return;
            }
        }

        System.out.println("Parking Full!");
    }

    public void removeVehicle(String vehicleNumber) {

        for (int i = 0; i < totalSlots; i++) {

            if (parkingSlots[i] != null &&
                    parkingSlots[i].getVehicleNumber().equals(vehicleNumber)) {

                parkingSlots[i] = null;

                System.out.println("Vehicle Removed Successfully!");
                return;
            }
        }

        System.out.println("Vehicle Not Found!");
    }

    public void searchVehicle(String vehicleNumber) {

        for (int i = 0; i < totalSlots; i++) {

            if (parkingSlots[i] != null &&
                    parkingSlots[i].getVehicleNumber().equals(vehicleNumber)) {

                System.out.println("Vehicle Found at Slot "
                        + (i + 1));
                return;
            }
        }

        System.out.println("Vehicle Not Found!");
    }

    public void displayStatus() {

        System.out.println("\n----- Parking Status -----");

        for (int i = 0; i < totalSlots; i++) {

            if (parkingSlots[i] == null) {
                System.out.println("Slot "
                        + (i + 1) + " : Empty");
            } else {
                System.out.println("Slot "
                        + (i + 1) + " : "
                        + parkingSlots[i].getVehicleNumber());
            }
        }
    }

    public int getParkedCount() {

        int count = 0;

        for (int i = 0; i < totalSlots; i++) {
            if (parkingSlots[i] != null) {
                count++;
            }
        }

        return count;
    }

    public int getAvailableSlots() {
        return totalSlots - getParkedCount();
    }
}

// Main Class
public class SmartParkingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ParkingSystem parking = new ParkingSystem(10);

        while (true) {

            System.out.println("\n====================================");
            System.out.println(" SMART PARKING MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("Available Slots : "
                    + parking.getAvailableSlots());
            System.out.println("Parked Vehicles : "
                    + parking.getParkedCount());

            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. View Parking Status");
            System.out.println("4. Search Vehicle");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Vehicle Number: ");
                    parking.parkVehicle(sc.next());
                    break;

                case 2:
                    System.out.print("Enter Vehicle Number to Remove: ");
                    parking.removeVehicle(sc.next());
                    break;

                case 3:
                    parking.displayStatus();
                    break;

                case 4:
                    System.out.print("Enter Vehicle Number: ");
                    parking.searchVehicle(sc.next());
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
