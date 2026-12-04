
/**
 * Represents a station and manages the bikes parked in its docks.
 * @author Mehdi Ben Jemia
 * @author Zakhar Alshuk
 */
public class Station {
    
	// ATTRIBUTES
    private final  String stationName;
    private final int capacity;
    private final Bike[] dockedBikes;
    private int dockedBikesCount;

    /**
     * Creates a station with the given capacity and free docks.
	 *
     * @param stationName the name that identifies the station
     * @param capacity the total number of docks
     * @param dockedBikes the array used to store parked bikes
     */
    public Station(String stationName, int capacity, Bike[] dockedBikes) {
        this.stationName = stationName;
        this.capacity = capacity;
        this.dockedBikes = dockedBikes;
        dockedBikesCount = 0;
    }

    /**
     * Returns the name that identifies the station.
	 *
     * @return the station name
     */
    public String getStationName() {return stationName;}

    /**
     * Returns the total number of docks at the station.
	 *
     * @return the station's capacity
     */
    public int getCapacity() {return capacity;}

    /**
     * Returns the number of docks that are currently occupied by bikes.
	 *
     * @return the number of parked bikes
     */
    public int getDockedBikesCount() {return dockedBikesCount;}

    /**
     * Creates an iterator over all the bikes currently parked at the station.]
	 *
     * @return an iterator that visits bikes in sorted order
     */
    public BikeIterator getBikeIterator() {return new BikeIterator(getSortedBikes(),
        dockedBikesCount);}

    /**
     * Checks whether current station has the given name.
	 *
     * @param otherStation the name to compare with current station
     * @return true if the names match
     */
    public boolean existsStation(String otherStation) {return stationName.equals(otherStation);}

    /**
     * Checks whether the station has a free dock.
	 *
     * @return true if at least one dock is available
     */
    public boolean existsFreeDock() {return dockedBikesCount < capacity;}

    /**
     * Checks whether the station is empty
	 *
     * @return true if there are no bikes parked at the station
     */
    public boolean isEmpty() {return dockedBikesCount == 0;}

    /**
     * Parks a bike in a free dock
	 *
     * @param newBike the bike to park
     */
    public void addBike(Bike newBike) {
        dockedBikes[dockedBikesCount] = newBike;
        dockedBikesCount++;
    }

    /**
     * Recharges every bike currently parked at the station.
	 *
     * @param elapsedMinutes the number of minutes since the last update
     * @pre elapsedMinutes >= 0
     */
    public void rechargeBike(int elapsedMinutes) {
        for (int i = 0; i < dockedBikesCount; i++) {
            dockedBikes[i].rechargingBattery(elapsedMinutes);
        }
    }

    /**
     * Checks whether the first bike comes before the second in station order.
     */
    private boolean priority(Bike first, Bike second){
        if( first.getBattery() != second.getBattery()) {
            return first.getBattery() > second.getBattery();
        }
        return first.getId().compareTo(second.getId()) < 0;
    }

    /**
     * Removes the bike with the highest battery level
	 *
     * @return the selected bike or null if no bike is available
     */
    public Bike pickupBike(){
        int bestIndex = -1;
        for  (int i = 0; i < dockedBikesCount; i++) {
            Bike candidate = dockedBikes[i];
            if (candidate.canBePicked()&&(bestIndex == -1 ||
                    priority(candidate, dockedBikes[bestIndex]))) {
                bestIndex = i;
            }
        }
        if (bestIndex == -1){
            return null;
        }
        Bike chosen = dockedBikes[bestIndex];

        for(int i = bestIndex; i < dockedBikesCount-1; i++){
            dockedBikes[i] = dockedBikes[i+1];
        }

        dockedBikesCount--;
        dockedBikes[dockedBikesCount] = null;
        return chosen;
    }

    /**
     * Returns a sorted copy of all parked bikes
	 *
     * @return the bikes in decreasing order of battery level
     */
    public Bike[] getSortedBikes(){
        Bike[] sortedBikes = new Bike[dockedBikesCount];

        for(int i = 0; i < dockedBikesCount; i++){
            sortedBikes[i] = dockedBikes[i];
        }
        for (int i =0; i < sortedBikes.length-1; i++){
            int bestId = i;
            for (int j = i+1; j < sortedBikes.length; j++){
                if(priority(sortedBikes[j], sortedBikes[bestId])){
                    bestId = j;
                }
            }
            Bike temp = sortedBikes[i];
            sortedBikes[i] = sortedBikes[bestId];
            sortedBikes[bestId] = temp;
        }

        return sortedBikes;
    }

}

/**
 * Visits the bikes in the array one at a time, in array order.
 */
 class BikeIterator {
    private Bike[] dockedBikes;
    private int dockedBikesCount;
    private int nextIndex;

    /**
     * Creates an iterator starting at the first bike in the array.
	 *
     * @param dockedBikes the array containing the bikes to visit
     * @param dockedBikesCount the number of bikes to visit
     * @pre 0 <= dockedBikesCount <= dockedBikes.lenght
     */
    public BikeIterator(Bike[] dockedBikes, int dockedBikesCount) {
        this.dockedBikes = dockedBikes;
        this.dockedBikesCount = dockedBikesCount;
        nextIndex = 0;
    }

    /**
     * Checks whether there is another bike to visit.
	 *
     * @return true if at least one bike remains
     */
    public boolean hasNext() {return nextIndex < dockedBikesCount;}

    /**
     * Returns the next bike and advances the iterator by one position.
	 *
     * @return the next bike in array order
     * @pre hasNext() is true
     */
    public Bike next() {return dockedBikes[nextIndex++];}
}

    