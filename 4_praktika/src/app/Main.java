package app;

import vehicles.ElectricCar;
import vehicles.Vehicle;
import vehicles.Car;

public class Main {
    public static void main(String[] args) {
        Car common_car=new Car("Toyota rav4", "22814x", "red", 2013, "Egor Abobov", 1226533, "Classic");
        System.out.println(common_car.vehicleType());
        common_car.setModel("Lamborgini");
        System.out.println(common_car.toString());
        ElectricCar common_elcar= new ElectricCar("Tesla model Y", "X12345", "black", 2077, "Ilon Mask", 1212231, "Electric", 220);
        System.out.println(common_elcar.vehicleType());
        common_elcar.setBatteryCapacity(120);
        System.out.println(common_elcar.toString());
    }
}