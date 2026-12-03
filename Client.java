
/**
 * This class defines the behavior of the Client/User
 * @author Mehdi Ben Jemia
 * @author Zakhar Alshuk
 */
public class Client {
    private Bike currentBike;
    private int pickupTime;
    private int complTrips; // completed trips
    private int totalMinutes;
    private final String userName;
    private int balance;
	
	private final static int MIN_BALANCE_TO_RIDE = 100;
	private final static int MINUTES_PER_BLOCK = 45;
	private final static int COST_PER_BLOCK = 100;

    public Client(String userName, int balance) {
        this.userName = userName;
        this.balance = balance;
    }
    public Bike getCurrentBike() {return currentBike;}
    public int getComplTrips() {return complTrips;}
    public int getTotalMinutes() {return totalMinutes;}

    public boolean isRiding(){return currentBike != null;}

    public String getUserName() {return userName;}
    public int getBalance() {return balance;}
    public boolean canPickBike() {return balance >= MIN_BALANCE_TO_RIDE;}
    
    public boolean existsClient(String otherClient) {return userName.equals(otherClient);}

    public void startRide(Bike bike , int timestamp ){
        currentBike = bike;
        pickupTime = timestamp;
    }
    public void pay(int amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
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