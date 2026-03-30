package Interfaces.MultiVehicleRentalSystem;

public class Bus implements Vehicle{
    public void rent() {
        System.out.println("Bus has been rented.");
    }

    @Override
    public void returnVehicle() {
        System.out.println("Bus has been returned.");
    }
}
