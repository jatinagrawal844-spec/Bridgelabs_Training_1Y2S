package Interfaces.MultiVehicleRentalSystem;

public class Bike implements Vehicle {
    public void rent() {
        System.out.println("Bike has been rented.");
    }

    @Override
    public void returnVehicle() {
        System.out.println("Bike has been returned.");
    }
}
