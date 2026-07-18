package day14.practical02;

public class ParkingTicket {

    Vehicle vehicle;
    double fee;

    public ParkingTicket(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.fee = calculateFee();
    }

    public double calculateFee() {
        int firstHourRate = vehicle.vehicleType == 1 ? 10 : 20;
        int additionalHourRate = vehicle.vehicleType == 1 ? 5 : 10;

        if (vehicle.hours == 1) {
            return firstHourRate;
        }
        return firstHourRate + (vehicle.hours - 1) * additionalHourRate;
    }

    public void displayTicket(int ticketNumber) {
        System.out.printf("TICKET %d: %s, %s, %d hours, Fee Rs. %.0f%n",
                ticketNumber, vehicle.vehicleNumber, vehicle.getVehicleTypeName(), vehicle.hours, fee);
    }
}