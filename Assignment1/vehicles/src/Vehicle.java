public class Vehicle {
    private final String brand;
    private final String model;
    private int year;

    public Vehicle(String brand, String model, int year) throws InvalidVehicleDetailException {
        if (year < 1886 || year > 2024) {
            throw new InvalidVehicleDetailException("연도는 1886년과 2024년 사이여야 합니다.");
        }
        if (brand == null || brand.isBlank() || model == null || model.isBlank()) {
            throw new InvalidVehicleDetailException("제조사와 모델명을 입력해야 합니다.");
        }
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) throws InvalidVehicleDetailException {
        if (year < 1886 || year > 2024) {
            throw new InvalidVehicleDetailException("연도는 1886년과 2024년 사이여야 합니다.");
        }
        this.year = year;
    }

    @Override
    public String toString() {
        return "Vehicle: brand = " + brand + ", model = " + model + ", year = " + year;
    }
}
