import com.phidget22.*;
public class Thermostat {
    // instance variables for events
    static double setTemp = 21; // set temperature in celsius
    static double currentTemp;
    static boolean color;

    // references to LEDs
    static DigitalOutput redLED;
    static DigitalOutput greenLED;
    
    public static void main(String[] args) throws Exception {
        // Creating all objects
        redLED = new DigitalOutput();
        greenLED = new DigitalOutput();
        TemperatureSensor temperatureSensor = new TemperatureSensor();
        DigitalInput redButton = new DigitalInput();
        DigitalInput greenButton = new DigitalInput();

        // Addressing
        redButton.setHubPort(0);
        redButton.setIsHubPortDevice(true);
        greenButton.setHubPort(5);
        greenButton.setIsHubPortDevice(true);
        redLED.setHubPort(1);
        redLED.setIsHubPortDevice(true);
        greenLED.setHubPort(4);
        greenLED.setIsHubPortDevice(true);

        // Opening LEDs
        redLED.open(1000);
        greenLED.open(1000);

        // Prints out temperature to user
        temperatureSensor.addTemperatureChangeListener(new TemperatureSensorTemperatureChangeListener() {
            public void onTemperatureChange(TemperatureSensorTemperatureChangeEvent e) {
                currentTemp = e.getTemperature();
                printTemp();
                changeColor();
            }
        });

        // Lowers set temperature & prints out temperature
        redButton.addStateChangeListener(new DigitalInputStateChangeListener() {
            public void onStateChange(DigitalInputStateChangeEvent e) {
                if (e.getState() == true) {
                    setTemp--;
                    printTemp();
                    changeColor();
                }
            }
        });

        // Increases set temperature & prints out temperature
        greenButton.addStateChangeListener(new DigitalInputStateChangeListener() {
            public void onStateChange(DigitalInputStateChangeEvent e) {
                if (e.getState() == true) {
                    setTemp++;
                    printTemp();
                    changeColor();
                }
            }
        });

        // Opening Buttons & TemperatureSensor
        redButton.open(1000);
        greenButton.open(1000);
        temperatureSensor.open(1000);

        // Ensure coding stays running
        while (true) {
            Thread.sleep(150);
        }
    }

    // Prints temperature to user
    private static void printTemp() {
        System.out.println("Set Temperature: " + setTemp + "°C");
        System.out.println("Current Temperature: " + currentTemp + "°C");
        //System.out.println("Set Temperature: " + (setTemp * (9.0/5) + 32) + "°C");
        //System.out.println("Current Temperature: " + (currrentTemp * (9.0/5) + 32) + "°C");
    }

    // Changes the color of the LED based on Set Temperature and Current Temperature
    // Red LED on if difference between both temperatures more than 2
    // Green LED on if differences between both temperatures less than or equal to 2s
    private static void changeColor() {
        color = (Math.abs(setTemp - currentTemp) > 2);
        try {
            redLED.setState(color);
            greenLED.setState(!color);
        } catch (PhidgetException ee) {
            System.out.println("Error Code: " + ee.getErrorCode());
            System.out.println("Description: " + ee.getDescription());
            System.out.println("Details: " + ee.getDetail());
        }
    }
}