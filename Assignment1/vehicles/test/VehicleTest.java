public class VehicleTest {
    public static void main(String[] args) throws Exception {
        VehicleManager manager = new VehicleManager();
        Car car = new Car("Honda", "Civic", 2024, 5);
        manager.addVehicle(car);
        try {
            manager.addVehicle(new Car("Honda", "Civic", 2024, 5));
            throw new AssertionError("중복 등록");
        } catch (DuplicateVehicleException expected) {
            if (manager.searchVehicle("Honda", "Civic") != car) throw new AssertionError("검색");
        }
        car.setYear(1886);
        for (int year : new int[]{1885, 2025}) {
            try {
                car.setYear(year);
                throw new AssertionError("연식 범위");
            } catch (InvalidVehicleDetailException expected) {
                if (car.getYear() != 1886) throw new AssertionError("연식 변경");
            }
        }
        try {
            car.setSeats(0);
            throw new AssertionError("좌석 수");
        } catch (InvalidVehicleDetailException expected) {
            if (car.getSeats() != 5) throw new AssertionError("좌석 변경");
        }
        manager.removeVehicle(car);
        try {
            manager.removeVehicle(car);
            throw new AssertionError("중복 삭제");
        } catch (VehicleNotFoundException expected) {
            System.out.println("VehicleTest PASS");
        }
    }
}
