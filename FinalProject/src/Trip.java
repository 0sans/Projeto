/**
 * @author Nathan Pinto
 * @author Yeva Tarasova
 */
public class Trip {

    private static final int BLOCK_MINUTES = 45;
    private static final int BLOCK_COST = 100;

    private int startTime;
    private int cost;
    private int duration;
    private Bike bikeInUse;

    public Trip(int startTime, Bike bikeInUse){
        this.startTime = startTime;
        cost = 0;
        duration = 0;
        this.bikeInUse = bikeInUse;
    }
    public void end(int endTime){
        duration = endTime-startTime;
        int blocks = (duration+BLOCK_MINUTES-1)/BLOCK_MINUTES;
        cost = blocks*BLOCK_COST;
    }

    public int getDuration(){
        return duration;
    }

    public int getCost(){
        return cost;
    }
    public Bike getBike(){
        return bikeInUse;
    }
}
