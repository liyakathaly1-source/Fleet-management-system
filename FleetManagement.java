import java.util.*;

class Vehicle {
    int vehicleId;
    String type;
    String status;

    Vehicle(int vehicleId, String type, String status) {
        this.vehicleId = vehicleId;
        this.type = type;
        this.status = status;
    }

    void display() {
        System.out.println("ID: " + vehicleId + ", Type: " + type + ", Status: " + status);
    }
}

class Driver {
    int driverId;
    String name;
    int vehicleId;

    Driver(int driverId, String name, int vehicleId) {
        this.driverId = driverId;
        this.name = name;
        this.vehicleId = vehicleId;
    }

    void display() {
        System.out.println("Driver ID: " + driverId + ", Name: " + name + ", Vehicle ID: " + vehicleId);
    }
}

class Trip {
    int vehicleId;
    double distance;
    String date;

    Trip(int vehicleId, double distance, String date) {
        this.vehicleId = vehicleId;
        this.distance = distance;
        this.date = date;
    }

    void display() {
        System.out.println("Vehicle ID: " + vehicleId + ", Distance: " + distance + " km, Date: " + date);
    }
}

public class FleetManagement {
    static ArrayList<Vehicle> vehicles = new ArrayList<>();
    static ArrayList<Driver> drivers = new ArrayList<>();
    static ArrayList<Trip> trips = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n--- Fleet Management System ---");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View Vehicles");
            System.out.println("3. Assign Driver");
            System.out.println("4. View Drivers");
            System.out.println("5. Add Trip");
            System.out.println("6. View Trips");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addVehicle(); break;
                case 2: viewVehicles(); break;
                case 3: assignDriver(); break;
                case 4: viewDrivers(); break;
                case 5: addTrip(); break;
                case 6: viewTrips(); break;
                case 7: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    static void addVehicle() {
        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        vehicles.add(new Vehicle(id, type, status));
        System.out.println("Vehicle Added!");
    }

    static void viewVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found!");
            return;
        }

        for (Vehicle v : vehicles) {
            v.display();
        }
    }

    static void assignDriver() {
        System.out.print("Enter Driver ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Driver Name: ");
        String name = sc.nextLine();

        System.out.print("Assign Vehicle ID: ");
        int vid = sc.nextInt();

        drivers.add(new Driver(id, name, vid));
        System.out.println("Driver Assigned!");
    }

    static void viewDrivers() {
        if (drivers.isEmpty()) {
            System.out.println("No drivers found!");
            return;
        }

        for (Driver d : drivers) {
            d.display();
        }
    }

    static void addTrip() {
        System.out.print("Enter Vehicle ID: ");
        int vid = sc.nextInt();

        System.out.print("Enter Distance (km): ");
        double dist = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        trips.add(new Trip(vid, dist, date));
        System.out.println("Trip Added!");
    }

    static void viewTrips() {
        if (trips.isEmpty()) {
            System.out.println("No trips found!");
            return;
        }

        for (Trip t : trips) {
            t.display();
        }
    }
}