
/**
 * This class stores a user balance , current ride and completed trips.
 * @author Mehdi Ben Jemia
 * @author Zakhar Alshuk
 */
public class Client {
	// ATTRIBUTES
    private Bike currentBike;
    private int pickupTime;
    private int complTrips; // completed trips
    private int totalMinutes;
    private final String userName;
    private int balance;
	
	// CONSTANTS
	private final static int MIN_BALANCE_TO_RIDE = 100;
	private final static int MINUTES_PER_BLOCK = 45;
	private final static int COST_PER_BLOCK = 100;

    /**
     * Creates a user with a start balance.
	 *
     * @param userName the names that identifies the user
     * @param balance the initial balance in cents
     * @pre userName is a valid username && balance >= 0
     */
    public Client(String userName, int balance) {
        this.userName = userName;
        this.balance = balance;
    }

    /**
     * Returns bike that is currently in ride.
	 *
     * @return the current bike, or null if the user is not riding
     */
    public Bike getCurrentBike() {return currentBike;}

    /**
     * Returns the number of the trips the user has completed.
	 *
     * @return the number of completed trips
     */
    public int getComplTrips() {return complTrips;}

    /**
     * Returns the total time the user has spent on a completed trip.
	 *
     * @return the total duration in minutes
     */
    public int getTotalMinutes() {return totalMinutes;}

    /**
     * Checks whether the user has a ride in progress
	 *
     * @return true if the user currently has a bike in use
     */
    public boolean isRiding(){return currentBike != null;}

    /**
     * Returns the name that identifies a user.
	 *
     * @return the user's nama
     */
    public String getUserName() {return userName;}

    /**
     * Returns the user's current balance.
	 *
     * @return the balance in cents
     */
    public int getBalance() {return balance;}

    /**
     * Checks whether the user has enough money to start a ride.
	 *
     * @return true if the balance is at least 100 cents
     */
    public boolean canPickBike() {return balance >= MIN_BALANCE_TO_RIDE;}

    /**
     * Checks whether current user has the given name
	 *
     * @param otherClient the name to compare with current user's name
     * @return true if the names match
     */
    public boolean existsClient(String otherClient) {return userName.equals(otherClient);}

    /**
     * Records the bike the user has picked up and the time the ride started.
	 *
     * @param bike the bike picked up by user
     * @param timestamp the pickup time in minutes
     */
    public void startRide(Bike bike , int timestamp ){
        currentBike = bike;
        pickupTime = timestamp;
    }

    /**
     * Adds a payment to the user's balance.
	 *
     * @param amount the amount to add in cents
     * @pre amount > 0
     */
    public void pay(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    /**
     * Ends the ride, calculates remaining battery level and deducts the price for ride.
     * Adds the completed trip and its duration to the user's totals.
	 *
     * @param timestamp the return time in minutes since the ride started
     * @return the price in cents , 100 cents per 45-minute block
     * @pre The user has a ride in progress && timestamp is later that the pickup time
     */
    public int rideCompletion(int timestamp){
        int duration = timestamp - pickupTime;
        int parts = 1 + (duration - 1)/MINUTES_PER_BLOCK;
        int cost = parts * COST_PER_BLOCK;
        currentBike.batteryUsage(duration);
        balance -= cost;
        complTrips++;
        totalMinutes += duration;
        currentBike  = null;
        return cost;
    }

    
    

}