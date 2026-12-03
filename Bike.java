
/**
 * This class establishes the limits, the functioning and the rules for renting electric bikes.
 * @author Mehdi Ben Jemia
 * @author  Zakhar Alshuk
 */
public class Bike {
    private final String bikeId;
    private int battery;

    /**
     * Creates a bike with a full charged battery.
     * @param bikeId the ID of the new bike
     * @pre bikeId is a valid bike ID.
     */
    public Bike(String bikeId) {
        this.bikeId = bikeId;
        battery = 100;
    }

    /**
     * Returns the ID used to identify the bike.
     * @return the bike ID.
     */
    public String getId() {return bikeId;}

    /**
     * Returns the current battery level.
     * @return the battery percentage , from 0 to 100
     */
    public int getBattery() {return battery;}

    /**
     * Cheks whether the bike has the given ID.
     * @param otherBike the ID to compare
     * @return true if the IDs match
     */
    public boolean existsBike(String otherBike) {return bikeId.equals(otherBike);}

    /**
     * Checks whether the bike has enough battery to start a trip.
     * @return true if the battery percentage at least 20%
     */
    public boolean canBePicked() {return battery >= 20;}

    /**
     * Calculates the battery usage
     * @param time
     */
    public void batteryUsage(int time) {
       battery -= (time/5);
       if (battery < 0) {
           battery = 0; 
       }
    }

    /**
     * Recharges the battery
     * @param time
     */
    public void rechargingBattery(int time) {
        int remain = 100 - battery;

        if (time > remain) {
            battery = 100;
        } else {
            battery += time;
        }
    }
}