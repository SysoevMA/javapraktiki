package vehicles;

public class ElectricCar extends Car {
    private double batteryCapacity;

    public ElectricCar(String name, int number, String type, double capacity) {
        this.setOwnerName(name);
        this.setInsuranceNumber(number);
        this.engineType = type;
        this.batteryCapacity = capacity;
    }

    public String getEngineType() {
        return this.engineType;
    }

    public void setEngineType(String type) {
        this.engineType = this.engineType;
    }

    public double getBatteryCapacity() {
        return this.batteryCapacity;
    }

    public void setBatteryCapacity(double capacity) {
        this.batteryCapacity = this.batteryCapacity;
    }
}
