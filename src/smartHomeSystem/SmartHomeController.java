package smartHomeSystem;

import java.util.Scanner;

public class SmartHomeController {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DeviceManager manager = new DeviceManager();

        System.out.print("Enter number of device to add: ");
        int numDevices = scanner.nextInt();
        scanner.nextLine();  

        for (int i = 0; i < numDevices; i++) {
            System.out.print("\n-------------------------");
            System.out.print("\nEnter device type (Light/Thermostat): ");
            String type = scanner.nextLine().trim();

            switch (type.toLowerCase()) {
                case "light":
                    System.out.print("Enter device name: ");
                    String lightName = scanner.nextLine();

                    System.out.print("Enter brightness level (0–100): ");
                    int brightness = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Is the light ON? (Yes/No): ");
                    String lightStatus = scanner.nextLine().trim();
                    boolean isLightOn = lightStatus.equalsIgnoreCase("Yes");

                    Light light = new Light(lightName, brightness, isLightOn);
                    manager.addDevice(light);
                    System.out.println("Device " + lightName + " got added successfully!");
                    break;

                case "thermostat":
                    System.out.print("Enter device name: ");
                    String thermoName = scanner.nextLine();

                    System.out.print("Enter temperature (°F): ");
                    double temperature = scanner.nextDouble();
                    scanner.nextLine(); 

                    System.out.print("Is the thermostat ON? (Yes/No): ");
                    String thermoStatus = scanner.nextLine().trim();
                    boolean isThermoOn = thermoStatus.equalsIgnoreCase("Yes");

                    Thermostat thermostat = new Thermostat(thermoName, temperature, isThermoOn);
                    manager.addDevice(thermostat);
                    System.out.println("Device " + thermoName + " got added successfully!");
                    break;

                default:
                	System.out.println("Enter device name: ");
                    System.out.print("Invalid device type, skipping...");
                    break;
            }
        }

     
        System.out.println();
        manager.displayAllDevices();

        scanner.close();
    }
}
