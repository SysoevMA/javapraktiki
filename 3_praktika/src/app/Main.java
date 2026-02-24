package app;

import vehicles.Car;
import vehicles.ElectricCar;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Car car = new Car();
        ElectricCar electricCar = new ElectricCar("Илья", 123458, "Electric", 50.0);
        System.out.println(car.getOwnerName());
        System.out.println(electricCar.getOwnerName());

        System.out.println(car.getInsuranceNumber());
        System.out.println(electricCar.getInsuranceNumber());

        System.out.println(electricCar.getEngineType());
        System.out.println(electricCar.getBatteryCapacity());
    }
}