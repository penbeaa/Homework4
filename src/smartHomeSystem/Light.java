package smartHomeSystem;

public class Light implements SmartDevice {

    private String name;        
    private final String type;  
    private int brightness;     
    private boolean isOn;       

 
    public Light(String name, int brightness, boolean isOn) {
        this.name = name;
        this.type = "Light";
        this.brightness = brightness;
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

   
    public void displayDeviceInfo() {
        System.out.println("Device: " + name);
        System.out.println("Type: " + type);
        System.out.println("Brightness: " + brightness + "%");
        System.out.println("Status: " + (isOn ? "ON" : "OFF"));
        System.out.println("---------------------------------");
    }
}
