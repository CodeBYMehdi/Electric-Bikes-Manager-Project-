import java.util.Scanner;

/**
 * @author Mehdi Ben Jemia
 * @author Zakhar Alshuk
 */

public class Main{
    // CONSTANTS
	
	// Generic messages
    private static final String INVALID_COMMAND_MSG = "Invalid command.";
    private static final String EXIT_MSG = "Application exited.";
	
	// Commands
    private static final String INSTALL = "install";
    private static final String EXIT = "exit";
    private static final String ADD = "add";
    private static final String REGISTER = "register";
    private static final String PICK_UP = "pickup";
    private static final String RETURN = "return";
    private static final String STATION = "station";
    private static final String PAY  = "pay";
    private static final String TOP = "top";
	
	// Station messages
    private static final String STATION_EXISTS = "Station %s already exists.%n";
    private static final String INVALID_CAPACITY = "Station %s cannot be created with %d docking stations.%n";
    private static final String STATION_SUCCESSFULLY_CREATED = "Station %s is available with %d docking stations.%n";
    private static final String EMPTY_STATION = "No bike available.%n";
    private static final String STATION_HAS_NO_BIKES = "Station %s has no bikes.%n";
    private static final String FULL_STATION = "Station %s is full.%n";
	
	// Bike messages
    private static final String BIKE_EXISTS = "Bike %s already exists.%n";
    private static final String INEXISTENT_STATION = "Station %s not found.%n";
    private static final String NO_FREE_DOCKS = "Station %s does not have available docks.%n";
    private static final String BIKE_SUCCESSFULLY_ADDED = "Station %s now has bike %s in one of its docking stations.%n";
    private static final String BIKE_SUCCESSFULLY_UNLOCKED = "Bike %s unlocked.%n";
    private static final String BIKE_SUCCESSFULLY_RETURNED = "Bike returned. Cost: %.2f euros.%n";
	
	// User messages
    private static final String USER_ALREADY_REGISTERED = "User %s already registered.%n";
    private static final String USER_SUCCESSFULLY_ADDED = "User %s successfully registered with balance %.2f euros.%n";
    private static final String INEXISTENT_USER = "User %s not registered.%n";
    private static final String INSUFFICIENT_BALANCE = "Insufficient balance.%n";
    private static final String USER_ALREADY_RIDING = "User %s already riding.%n";
    private static final String USER_NOT_RIDING = "User %s is not riding.%n";
    private static final String INVALID_AMOUNT = "Invalid amount %.2f euros.%n";
    private static final String BALANCE_SUCCESSFULLY_UPDATED = "%s has a balance of %.2f euros.%n";
	
	// Top command related messages
    private static final String NO_TOP_MSG = "No trips registered." ;
    private static final String TOP_PRINT = "%s, %d, %d minutes.%n";
    
	// Docks related messages
    private static final String OCCUPIED_DOCKS = "%s: %d/%d docks occupied.%n";
    private static final String BIKES_IN_STATION = "%s, %d%%.%n";
	
	// Array capacity integers.
    private static  final int INITIAL_STATIONS_CAPACITY = 10;
    private static final int INITIAL_BIKES_CAPACITY = 10;
    private static  final int INITIAL_CLIENTS_CAPACITY = 10;

    private static  final int CENT_TO_EURO_COEFFICIENT = 100;

    // ARRAYS INITIALIZATION
    
    private Station[] stations = new Station[INITIAL_STATIONS_CAPACITY];
    private int stationsCount = 0;
    
    private Bike[] bikes = new Bike[INITIAL_BIKES_CAPACITY];
    private int bikesCount = 0;
    
    private Client[] clients = new Client[INITIAL_CLIENTS_CAPACITY];
    private int clientsCount = 0;
    private int currentTime=0;

    // Grows arrays filled with Station objects.
    private void growStations() {
        Station[] moreStations = new Station[stations.length + INITIAL_STATIONS_CAPACITY];

        for (int i = 0; i < stations.length; i++) {
            moreStations[i] = stations[i];
        }
        
        stations = moreStations;
    } 
	
	/**
     * Computes the elapsed time between the
	 * input timestamp and the current time.
	 *
     * @param timestamp the new time in minutes
     */
    private void updateTime(int timestamp){
        int elapsedMinutes = timestamp-currentTime;

        for (int i = 0; i < stationsCount; i++) {
            stations[i].rechargeBike(elapsedMinutes);
        }
        currentTime = timestamp;
    }
	
	// Grows arrays filled with Bike objects.
    private void growBikes() {
        Bike[] moreBikes = new Bike[bikes.length + INITIAL_BIKES_CAPACITY];
        
        for (int i = 0; i < bikesCount; i++) {
            moreBikes[i] = bikes[i];
        }
        
        bikes = moreBikes;
    }
    
	// Grows arrays filled with Client objects.
    private void growClients() {
        Client[] moreClients = new Client[clients.length + INITIAL_CLIENTS_CAPACITY];
        
        for (int i = 0; i < clientsCount; i++) {
            moreClients[i] = clients[i];
        }
        
        clients = moreClients;
    }
    
	/** 
	* Finds the station with a given station name in an array 
	* filled with Station objects.
	*
    * @param stationName the name of the station
    * @return the station or null if it does not exist
    */
	private Station findStation(String stationName) {
        for (int i = 0; i<stationsCount; i++) {
            if (stations[i].existsStation(stationName)) {
                return stations[i];
            }
        }
        return null;
    }
    
	/** 
	* Finds the bike with a given bike Id in an array filled with Bike objects.
	*
	* @param bikeId the id of the bike
    * @return the bike or null if it does not exist
	*/
    private Bike findBike(String bikeId) {
        for (int i = 0; i < bikesCount; i++) {
            if (bikes[i].existsBike(bikeId)) {
                return bikes[i];
            }
        }
        return null;
    }
    
	/** 
	* Finds the client with a given user name in 
	* an array filled with Client objects.
	*
    * @param userName the name of the client
    * @return the client or null if not registered
	*/
	private  Client findClient(String userName) {
        for (int i = 0; i < clientsCount; i++) {
            if (clients[i].existsClient(userName)) {
                return clients[i];
            }
        }
        return null;
    }
    
	/**
	* Creates a new station with a given name and capacity.
	*
	* @param in user input of the station name and the capacity
	*/
    private void processInstall(Scanner in) {
        String stationName = in.next();
        int capacity = in.nextInt();
        
        Station correspondingStation = findStation(stationName);

        if (correspondingStation != null) {
            System.out.printf(STATION_EXISTS, stationName);
        } else if (capacity <= 0) {
            System.out.printf(INVALID_CAPACITY, stationName, capacity);
        } else {
            Bike[] dockedBikes = new Bike[capacity];
            Station newStation = new Station(stationName, capacity, dockedBikes);
            if (stationsCount == stations.length) {
                growStations();
            }
            stations[stationsCount] = newStation;
            stationsCount++;
            
            System.out.printf(STATION_SUCCESSFULLY_CREATED, stationName, capacity);
        }
        
    }
	
	// Prints the exit message.
    private void processExit(){System.out.println(EXIT_MSG);}
    
	/** 
	* Docks a new bike with a given Id in a given station.
	*
	* @param in user input of the bike Id and the station name
	*/
    private void processAdd(Scanner in) {
        String bikeId = in.next();
        String stationName = in.next();
        
        Bike correspondingBike = findBike(bikeId);
        Station correspondingStation = findStation(stationName);
        
        if (correspondingBike != null) {
            System.out.printf(BIKE_EXISTS, bikeId);
        } else if (correspondingStation == null) {
            System.out.printf(INEXISTENT_STATION, stationName);
        } else if (!correspondingStation.existsFreeDock()) {
            System.out.printf(NO_FREE_DOCKS, stationName);
        } else {
            Bike newBike = new Bike(bikeId);
            if (bikesCount == bikes.length) {
                growBikes();
            }
            correspondingStation.addBike(newBike);
            bikes[bikesCount] = newBike;
            bikesCount++;
            
            System.out.printf(BIKE_SUCCESSFULLY_ADDED, stationName, bikeId);
        }
    }
	
	/** 
	* Creates a new client with a given user name and balance.
	*
	* @param in user input of the user name and the balance
	*/
    private void processRegister(Scanner in){
        String userName = in.next();
        int balance = in.nextInt();
        
        if (findClient(userName) != null) {
            System.out.printf(USER_ALREADY_REGISTERED, userName);
        } else {
            if (balance < 0) {
                balance = 0;
            }
            Client newClient = new Client(userName, balance);
            if (clientsCount == clients.length) {
                growClients();
            }
            clients[clientsCount] = newClient;
            clientsCount++;
            
            System.out.printf(USER_SUCCESSFULLY_ADDED, userName, 
                (double) balance/CENT_TO_EURO_COEFFICIENT);   
        }
    }
	
	/** 
	* Creates an operation where a given user 
	* in a given station at a given timestamp gets 
	* the bike with the most battery in the station.
	*
	* @param in user input of the user name, the station name and the timestamp
	*/
    private void processPickUp(Scanner in) {
        String userName = in.next();
        String stationName = in.next();
        int timestamp = in.nextInt();

        updateTime(timestamp);
        Client client = findClient(userName);
        Station station = findStation(stationName);

        if (client == null) {
            System.out.printf(INEXISTENT_USER, userName);
        } else if (station == null) {
            System.out.printf(INEXISTENT_STATION, stationName);
        } else if (client.isRiding()) {
            System.out.printf(USER_ALREADY_RIDING, userName);
        } else if (!client.canPickBike()) {
            System.out.printf(INSUFFICIENT_BALANCE);
        } else {
            Bike pickedBike = findStation(stationName).pickupBike();
            if (pickedBike == null) {
                System.out.printf(EMPTY_STATION);
            } else {
                findClient(userName).startRide(pickedBike, timestamp);
                System.out.printf(BIKE_SUCCESSFULLY_UNLOCKED, pickedBike.getId());
            }
        }
    }
      
	/** 
	* Creates an operation where a given user 
	* returns a bike in a given station 
	* at a given timestamp.
	*
	* @param in user input of the user name, the station name and the timestamp
	*/
    private void processReturn(Scanner in){
        String userName = in.next();
        String stationName = in.next();
        int timestamp = in.nextInt();
        updateTime(timestamp);

        Client client = findClient(userName);
        Station station = findStation(stationName);
        
        if (client == null) {
            System.out.printf(INEXISTENT_USER, userName);
        } else if (station== null) {
            System.out.printf(INEXISTENT_STATION, stationName);
        } else if (!client.isRiding()) {
            System.out.printf(USER_NOT_RIDING, userName);
        } else {
            if (!station.existsFreeDock()) {
                System.out.printf(FULL_STATION, stationName);
            } else {
                Bike usedBike = findClient(userName).getCurrentBike();
                findStation(stationName).addBike(usedBike);
                int price = findClient(userName).rideCompletion(timestamp);
                System.out.printf(BIKE_SUCCESSFULLY_RETURNED, 
                    (double) price/CENT_TO_EURO_COEFFICIENT);
            }
        }
    }
	
	/** 
	* Displays the docked bikes and their respective 
	* battery levels in a given station at a given timestamp. (via printStation)
	*
	* @param in user input of the station name and the timestamp
	*/
    private void processStation(Scanner in){
        String stationName = in.next();
        int timestamp = in.nextInt();
        updateTime(timestamp);

        Station station = findStation(stationName);
        if (station == null) {
            System.out.printf(INEXISTENT_STATION, stationName);
        }else if (station.isEmpty()) {
            System.out.printf(STATION_HAS_NO_BIKES, stationName);
        } else {
            printStation(station);
        }
    }
	
	/**
	* Displays the docked bikes and their respective 
	* battery levels in a given station at a given timestamp.
	*
	* @param station the station to display
	*/
    private void printStation(Station station) {
        System.out.printf(OCCUPIED_DOCKS,
                station.getStationName(),
                station.getDockedBikesCount(),
                station.getCapacity());
        BikeIterator bikeIterator = station.getBikeIterator();
        while (bikeIterator.hasNext()) {
            Bike bike = bikeIterator.next();
            System.out.printf(BIKES_IN_STATION, bike.getId(), bike.getBattery());
        }
    }
	
	/**
	* Adds a positive amount to a given client's balance.
	*
	* @param in user input of the user name of the client and the amount to add
	*/
    private void processPay(Scanner in){
        String userName = in.next();
        int amount = in.nextInt();
        
        if (findClient(userName) == null) {
            System.out.printf(INEXISTENT_USER, userName);
        } else if (amount <= 0) {
            System.out.printf(INVALID_AMOUNT, (double) amount/CENT_TO_EURO_COEFFICIENT);
        } else {
            findClient(userName).pay(amount);
            System.out.printf(BALANCE_SUCCESSFULLY_UPDATED, userName, 
                (double) findClient(userName).getBalance()/CENT_TO_EURO_COEFFICIENT);
        }
    }
	
	/**
	* Finds the highest number completed trips among all clients.
	*
	* @return mostTripsCount the highest number of completed trips or 0 if none
	*/
    private int topTrips(){
		
        int mostTripsCount = 0;
        for (int i =0 ; i < clientsCount; i++){
            if (clients[i].getComplTrips() > mostTripsCount){
                mostTripsCount = clients[i].getComplTrips();
            }
        } return mostTripsCount;
    }
	
	/**
	* Compares two clients with total minutes for the ranking.
	*
	* @param first the first client
	* @param second the second client
	* @return true if first is ranked before second or false if second is ranked 
	* before first
	*/
    private boolean topPlaces(Client first, Client second){
        if (first.getTotalMinutes() != second.getTotalMinutes()) {
            return first.getTotalMinutes() > second.getTotalMinutes();
        }
        return first.getUserName().compareTo(second.getUserName())<0;
    }
	
	/**
	* Sorts the clients of the array with a selection sort
	* using topPlaces
	*
	* @param top the array of clients to sort
	* @param count number of clients to sort
	*/
    private void sortTop(Client[] top, int count){
        for(int i =0 ; i < count; i++){
            int bestId = i;
            for(int j =i+1 ; j < count ; j++){
                if(topPlaces(top[j], top[bestId])){
                    bestId = j;
                }
            }
            Client temp = top[i];
            top[i] = top[bestId];
            top[bestId] = temp;
        }

    }
	
	/**
	* Prints the name, completed trips and total minutes of each client.
	*
	* @param top the array of clients to print
	* @param count number of clients to print
	*/
    private void printTop(Client[] top, int count){
        for (int i =0 ; i < count; i++){
            Client client = top[i];
            System.out.printf(TOP_PRINT, client.getUserName(),
                    client.getComplTrips(),
                    client.getTotalMinutes());
        }
    }
	
	/**
	* Displays the clients with the most completed trips sorted
	*/
    private void processTop(){
        int mostTripsCount = topTrips();
        if(mostTripsCount == 0) {
            System.out.println(NO_TOP_MSG);
            return;
        }
        Client[] top = new Client[clientsCount];
        int count = 0;
        for (int i =0 ; i < clientsCount; i++){
            if (clients[i].getComplTrips() == mostTripsCount){
                top[count] = clients[i];
                count++;
            }
        }
        sortTop(top, count);
        printTop(top, count);
    }
	
	/**
	* Prints a message for an unknown command.
	*/
    private void processUnknownCommand(){System.out.println(INVALID_COMMAND_MSG);}
    
    /**
	* Main loop that executes each command input 
	* if the command is exit in this case the loop stops
	*
	* @param in user input of the commands
	*/
    private void processCommands(Scanner in){
        String command = in.next();
        while(!command.equals(EXIT)) {
            executeOperations(in, command);
            in.nextLine();
            command = in.next();
        }
        processExit();
    }

	/**
	* Associates a function to call to each command
	*
	* @param in user input of the command
	* @param command command to execute
	*/
    private  void executeOperations(Scanner in, String command) {
        switch (command) {
            case INSTALL -> processInstall(in);
            case EXIT -> processExit();
            case ADD -> processAdd(in);
            case REGISTER -> processRegister(in);
            case PICK_UP -> processPickUp(in);
            case RETURN -> processReturn(in);
            case STATION -> processStation(in);
            case PAY -> processPay(in);
            case TOP -> processTop();
            default -> processUnknownCommand();
        }
    }
    
    /**
	* Program launch point.
	*/
    public static void main(String[] args) {
        Scanner in =  new Scanner(System.in);
        Main program = new Main();
        program.processCommands(in);
        in.close();
    }
}
