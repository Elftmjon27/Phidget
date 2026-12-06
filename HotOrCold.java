import com.phidget22.*;
public class HotOrCold {
    static double temp; // recorded temperature
    static boolean color; // true if temp outside 20°C - 24°C interval, false if between 20°C and 24°C inclusively

    public static void main (String[] args) throws Exception {
        // Creating TemperatureSenor & DigitalOutput Objects
        TemperatureSensor temperatureSensor = new TemperatureSensor();
        DigitalOutput redLED = new DigitalOutput();
        DigitalOutput greenLED = new DigitalOutput();

        // Addressing LEDs
        redLED.setHubPort(1);
        redLED.setIsHubPortDevice(true);
        greenLED.setHubPort(4);
        greenLED.setIsHubPortDevice(true);

        // Opening LEDs
        redLED.open(1000);
        greenLED.open(1000);

        // Event that prints out temperature when temperature changes
        // Red LED on if temperature is lower than 20°C or higher than 24°C
        // Green LED on if temperature is between 20°C and 24°C inclusively
        temperatureSensor.addTemperatureChangeListener(new TemperatureSensorTemperatureChangeListener() {
            public void onTemperatureChange(TemperatureSensorTemperatureChangeEvent e) {
                temp = e.getTemperature();
                color = !(temp >= 20 && temp <= 24);
                System.out.println("Temperature: " + temp + "°C");
                //System.out.println("Temperature: " + (e.getTemperature() * (9.0/5) + 32) + "°F");
                try {
                    redLED.setState(color);
                    greenLED.setState(!color);
                } catch (PhidgetException ee) {
                    System.out.println("Error Code: " + ee.getErrorCode());
                    System.out.println("Description: " + ee.getDescription());
                    System.out.println("Details: " + ee.getDetail());
                }
            }
        });

        // Opening Temperature Sensor
        temperatureSensor.open(1000);

        // Ensure coding stays running
        while (true) {
            Thread.sleep(150);
        }
    }
}