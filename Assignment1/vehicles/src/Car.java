public class Car extends Vehicle {
    private int seats;

    public Car(String brand, String model, int year, int seats) throws InvalidVehicleDetailException {
        super(brand, model, year);
        if (seats <= 0) {
            throw new InvalidVehicleDetailException("좌석 수는 적어도 1개 이상이어야 합니다.");
        }
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) throws InvalidVehicleDetailException {
        if (seats <= 0) {
            throw new InvalidVehicleDetailException("좌석 수는 적어도 1개 이상이어야 합니다.");
        }
        this.seats = seats;
    }

    @Override
    public String toString() {
        return "Car: brand = " + getBrand() + ", model = " + getModel() + ", year = " + getYear() + ", seats = " + seats;
    }
}
