package gettingstarted;
import com.phidget22.*;
public class TugOfWar {
	DigitalOutput redLED = new DigitalOutput();
	DigitalOutput greenLED = new DigitalOutput();
	
	redLED.setHubPort(1);
    redLED.setIsHubPortDevice(true);
    greenLED.setHubPort(4);
    greenLED.setIsHubPortDevice(true);
    
    redLED.open(1000*10);
    greenLED.open(1000*10);
    
    int redCount = 0;
    int greenCount = 0;
}
