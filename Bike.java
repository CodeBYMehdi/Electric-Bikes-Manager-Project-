
/**
 * This class establishes the limits, 
 * the functioning and the rules
 * for renting electric bikes.
 *
 * @authors Mehdi Ben Jemia, Zakhar Alshuk
 * @version 0.0.1
 */
public class Bike {
    private final String bikeId;
    private int battery;
    
    public Bike(String bikeId) {
        this.bikeId = bikeId;
        battery = 100;
    }
    
    public String getId() {return bikeId;}
    public int getBattery() {return battery;}
    
    public boolean existsBike(String otherBike) {return bikeId.equals(otherBike);}
    
    public boolean canBePicked() {return battery >= 20;}
    
    public boolean isFullyCharged() {return battery == 100;}
    
    public void batteryUsage(int time) {
       battery -= (time/5);
       if (battery < 0) {
           battery = 0; 
       }
    }
    
    public void rechargingBattery(int time) {
        int remain = 100 - battery;

        if (time > remain) {
            battery = 100;
        } else {
            battery += time;
        }
    }
}