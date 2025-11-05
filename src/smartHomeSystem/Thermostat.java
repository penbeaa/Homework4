package smartHomeSystem;

public class Thermostat implements SmartDevice {

   
    private String name;         
    private final String type;    
    private double temperature;   
    private boolean isOn;         


    public Thermostat(String name, double temperature, boolean isOn) {
        this.name = name;
        this.type = "Thermostat";
        this.temperature = temperature;
        this.isOn = isOn;
    }

 
    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(name + " is now ON.");
    }

    
    @Override
    public void turnOff() {
        isOn = false;
        System.out.println(name + " is now OFF.");
    }

    @Override
    public void displayDeviceInfo() {
        System.out.println("Device: " + name);
        System.out.println("Type: " + type);
        System.out.println("Temperature: " + temperature + "°F");
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
        System.out.println("---------------------------------");
    }


    public void setTemperature(double temperature) {
        this.temperature = temperature;
        System.out.println(name + " temperature set to " + temperature + "°F.");
    }

    public double getTemperature() {
        return temperature;
    }
}
