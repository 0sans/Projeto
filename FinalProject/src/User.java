/**
 * @author Nathan Pinto
 * @author Yeva Tarasova
 */
public class User {

    private static final int MIN_BALANCE = 100;
    private static final int DEFAULT_CAPACITY = 20;
    private static final int GROWN_FACTOR = 2;

    private String userName;
    private int balance;
    private int accumulatedTime;
    private int numTrips;
    private boolean riding;
    private Trip trip;

    public User(String userName ,int balance){
        this.userName = userName;
        this.balance = balance;
        numTrips = 0;//size
        accumulatedTime = 0;
        riding = false;
        trip = null;
    }

    public String getUserName(){
        return this.userName;
    }

    public void addBalance(int amount){
        balance +=amount;
    }

    public int getBalance(){
        return this.balance;
    }

    public int getNumTrips(){
        return this.numTrips;
    }

    public Trip getTrip(){
        return this.trip;
    }

    public boolean canPickUp (){
        return this.balance >= MIN_BALANCE && !this.riding;
    }

    public int getTotalTime(){return accumulatedTime;}
    public boolean isRiding(){
        return this.riding;
    }

    public void initiateRide(int time, Bike bikeInUse){
        this.riding = true;
        trip = new Trip(time, bikeInUse);
    }
    public void endRide(int endTime){
        trip.end(endTime);
        balance -= this.trip.getCost();
        accumulatedTime += this.trip.getDuration();
        numTrips++;
        trip = null;
        riding = false;
    }
    public int getCost(int endTime){
        trip.end(endTime);
        return trip.getCost();
    }
    public Bike getBike(){
        return this.trip.getBike();
    }

    public int compareTo(User other){
        int result = this.numTrips - other.getNumTrips();
        if(result!=0)
            return result;
        else{
            result = this.accumulatedTime - other.getTotalTime();
            if(result!=0)
                return result;
            else{
                result = other.getUserName().compareTo(this.userName);
                return result;
            }
        }
    }

}
