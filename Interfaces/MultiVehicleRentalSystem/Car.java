package Interfaces.MultiVehicleRentalSystem;

interface Vehicle {
    void rent();
    void returnVehicle();
}

public class Car implements Vehicle {
    public void rent() {
        System.out.println("Car has been rented.");
    }

    @Override
    public void returnVehicle() {
        System.out.println("Car has been returned.");
    }
}
