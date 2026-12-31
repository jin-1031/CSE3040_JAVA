public class Main {
    public static void main(String[] args) {
        VehicleManager vehicleManager = new VehicleManager();

        try {
            Vehicle vehicle1 = new Vehicle("Toyota", "Corolla", 2015);
            Vehicle vehicle2 = new Car("Honda", "Civic", 2020, 5);
            Vehicle vehicle3 = new Motorcycle("Yamaha", "YZF-R3", 2022, true);

            vehicleManager.addVehicle(vehicle1);
            vehicleManager.addVehicle(vehicle2);
            vehicleManager.addVehicle(vehicle3);

            System.out.println("All vehicles:");
            vehicleManager.printAllVehicles();

            System.out.println("\nSearching for 'Toyota Corolla':");
            Vehicle foundVehicle = vehicleManager.searchVehicle("Toyota", "Corolla");
            System.out.println("Found vehicle: " + foundVehicle);

            System.out.println("\nAttempting to add duplicate vehicle:");
            vehicleManager.addVehicle(vehicle1);

        } catch (InvalidVehicleDetailException e) {
            System.out.println("Invalid vehicle detail: " + e.getMessage());
        } catch (DuplicateVehicleException e) {
            System.out.println("Duplicate vehicle: " + e.getMessage());
        } catch (VehicleNotFoundException e) {
            System.out.println("Vehicle not found: " + e.getMessage());
        }

        try {
            System.out.println("\nRemoving 'Honda Civic':");
            Vehicle vehicleToRemove = vehicleManager.searchVehicle("Honda", "Civic");
            vehicleManager.removeVehicle(vehicleToRemove);
            System.out.println("Vehicle removed successfully.");

            System.out.println("\nAttempting to remove a non-existent vehicle:");
            vehicleManager.removeVehicle(vehicleToRemove);

        } catch (VehicleNotFoundException e) {
            System.out.println("Vehicle not found: " + e.getMessage());
        }

        try {
            System.out.println("\nCreating a car with 0 seats:");
            new Car("Ford", "Fusion", 2018, 0);

        } catch (InvalidVehicleDetailException e) {
            System.out.println("Invalid vehicle detail: " + e.getMessage());
        }

        try {
            System.out.println("\nCreating a vehicle with year 1800:");
            new Vehicle("Ford", "Model T", 1800);

        } catch (InvalidVehicleDetailException e) {
            System.out.println("Invalid vehicle detail: " + e.getMessage());
        }
    }
}
