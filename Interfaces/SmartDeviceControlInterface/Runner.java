package Interfaces.SmartDeviceControlInterface;

public class Runner {
    public static void main(String[] args) {

        // Polymorphism using interface reference
        SmartDevice device1 = new Light();
        SmartDevice device2 = new AC();
        SmartDevice device3 = new TV();

        SmartDevice[] devices = {device1, device2, device3};

        // Control all devices
        for (SmartDevice device : devices) {
            device.turnOn();
            device.turnOff();
            System.out.println("-------------------");
        }
    }
}
