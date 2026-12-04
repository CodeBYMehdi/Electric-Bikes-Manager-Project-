
/**
 * This class establishes the limits, the functioning and the rules for renting electric bikes.
 * @author Mehdi Ben Jemia
 * @author  Zakhar Alshuk
 */
public class Bike {
	//ATTRIBUTES
    private final String bikeId;
    private int battery;
	
	//CONSTANTS
	private static final int FULL_BATTERY = 100;
	private static final int MIN_PICKUP_BATTERY = 20;
	private static final int MINUTES_PER_BATTERY_PERCENT = 5;

    /**
     * Creates a bike with a fully charged battery.
	 *
     * @param bikeId the ID of the new bike
     * @pre bikeId is a valid bike ID.
     */
    public Bike(String bikeId) {
        this.bikeId = bikeId;
        battery = FULL_BATTERY;
    }

    /**
     * Returns the bike's ID.
	 *
     * @return the bike ID.
     */
    public String getId() {return bikeId;}

    /**
     * Returns the current battery level.
	 *
     * @return the battery percentage, from 0 to 100
     */
    public int getBattery() {return battery;}

    /**
     * Checks whether the bike has the given ID.
	 *
     * @param otherBike the ID to compare
     * @return true if the IDs match
     */
    public boolean existsBike(String otherBike) {return bikeId.equals(otherBike);}

    /**
     * Checks whether the bike has enough battery to start a trip.
	 *
     * @return true if the battery percentage is at least 20%
     */
    public boolean canBePicked() {return battery >= MIN_PICKUP_BATTERY;}

    /**
     * Reduces battery by one percent for every five minutes of ride.
	 *
     * @param time the duration of the trip in minutes
     * @pre time >= 0
     */
    public void batteryUsage(int time) {
       battery -= (time/MINUTES_PER_BATTERY_PERCENT);
       if (battery < 0) {
           battery = 0; 
       }
    }

    /**
     * Recharges the battery by one percent per minute, up to 100%.
	 *
     * @param time the number of minutes spent at a dock
     * @pre time >= 0
     */
    public void rechargingBattery(int time) {
        int remain = FULL_BATTERY - battery;

        if (time > remain) {
            battery = FULL_BATTERY;
        } else {
            battery += time;
        }
    }
}