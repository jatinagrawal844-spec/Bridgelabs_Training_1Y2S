package Interfaces.MultiVehicleRentalSystem;

public class Runner {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        Vehicle v3 = new Bus();

        Vehicle[] vehicles = {v1, v2, v3};

        for (Vehicle v : vehicles) {
            v.rent();
            v.returnVehicle();
            System.out.println("----------------------");
        }
    }
}
