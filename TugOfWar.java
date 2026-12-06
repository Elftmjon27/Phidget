import com.phidget22.*;
public class TugOfWar {
    // instance variables that counts how many times their button has been pressed
    static int redCount = 0;
    static int greenCount = 0;

    public static void main(String[] args) throws Exception {
        // Creating DigitalInput & DigitalOutput Objects
        DigitalInput redButton = new DigitalInput();
        DigitalInput greenButton = new DigitalInput();
        DigitalOutput redLED = new DigitalOutput();
        DigitalOutput greenLED = new DigitalOutput();

        // Creating Events
        redButton.addStateChangeListener(new DigitalInputStateChangeListener () {
            public void onStateChange(DigitalInputStateChangeEvent e) {
                if (e.getState() == true) {
                    redCount++;
                }
            }
        });

        greenButton.addStateChangeListener(new DigitalInputStateChangeListener () {
            public void onStateChange(DigitalInputStateChangeEvent e) {
                if (e.getState() == true) {
                    greenCount++;
                }
            }
        });
        
        // Addressing
        redButton.setHubPort(0);
        redButton.setIsHubPortDevice(true);
        greenButton.setHubPort(5);
        greenButton.setIsHubPortDevice(true);
        redLED.setHubPort(1);
        redLED.setIsHubPortDevice(true);
        greenLED.setHubPort(4);
        greenLED.setIsHubPortDevice(true);
        
        // Opening
        redButton.open(1000);
        greenButton.open(1000);
        redLED.open(1000);
        greenLED.open(1000);
        
        // loops until button has been pressed 10 or more times
        while (redCount < 10 && greenCount < 10) {
            Thread.sleep(150);
        }

        // Variable unchnaged when buttons continued to be pressed, reserves winner
        // Only need one's count b/c if redTotal < 10, then we know other one is above 10
        int redTotal = redCount;

        // Flashes both LEDs once
        redLED.setState(true);
        greenLED.setState(true);

        Thread.sleep(1000);

        redLED.setState(false);
        greenLED.setState(false);

        Thread.sleep(1000);

        // Recognizing winner
        DigitalOutput ref;
        if (redTotal >= 10) {
            ref = redLED;
        } else {
            ref = greenLED;
        }

        // Flashes winner's light 5 times
        for (int i = 0; i < 5; i++) {
            ref.setState(true);
            Thread.sleep(500);
            ref.setState(false);
            Thread.sleep(500);
        }

        // closing connections
        redButton.close();
        greenButton.close();
        redLED.close();
        greenLED.close();
    }
}
