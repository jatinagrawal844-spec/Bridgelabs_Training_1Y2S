package Interfaces.SmartDeviceControlInterface;

interface SmartDevice {
    void turnOn();
    void turnOff();
}

public class Light implements SmartDevice {
    public void turnOn() {
        System.out.println("Light is turned ON");
    }

    @Override
    public void turnOff() {
        System.out.println("Light is turned OFF");
    }

}
