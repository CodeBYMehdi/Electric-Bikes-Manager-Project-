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