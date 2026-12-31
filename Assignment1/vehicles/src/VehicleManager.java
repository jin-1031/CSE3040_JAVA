import java.util.ArrayList;
import java.util.List;

public class VehicleManager {
    private final List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) throws DuplicateVehicleException {
        for (Vehicle existing : vehicles) {
            if (existing.getBrand().equals(vehicle.getBrand()) && existing.getModel().equals(vehicle.getModel())) {
                throw new DuplicateVehicleException("해당 차량이 이미 존재합니다.");
            }
        }
        vehicles.add(vehicle);
    }

    public Vehicle searchVehicle(String brand, String model) throws VehicleNotFoundException {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getBrand().equals(brand) && vehicle.getModel().equals(model)) {
                return vehicle;
            }
        }
        throw new VehicleNotFoundException("검색한 차량이 존재하지 않습니다.");
    }

    public void removeVehicle(Vehicle vehicle) throws VehicleNotFoundException {
        vehicles.remove(searchVehicle(vehicle.getBrand(), vehicle.getModel()));
    }

    public void printAllVehicles() {
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
    }
}
