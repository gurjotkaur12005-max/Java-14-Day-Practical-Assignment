package day14.practical02;

public class Vehicle {

    String vehicleNumber;
    int vehicleType;
    int hours;

    public Vehicle(String vehicleNumber, int vehicleType, int hours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.hours = hours;
    }

    public String getVehicleTypeName() {
        return vehicleType == 1 ? "Two-wheeler" : "Car";
    }
}