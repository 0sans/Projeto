/**
 * @author Nathan Pinto
 * @author Yeva Tarasova
 */

public class Bike {
    private static final int FULL_BATTERY = 100;
    private static final int MIN_BATTERY = 0;
    private static final int MIN_BATTERY_TO_USE = 20;
    // Battery decreases 1 point per 5 minutes of trip (e.g. 25 min → -5)
    private static final int MINUTES_PER_BATTERY_UNIT= 5;

    private String bikeId;
    private int batteryLevel;
    private int lastUpdate;
    private boolean docked;

    /**
     * Creates a new Bike with full battery, ready to be parked.
     * @param bikeId the bike's unique identifier. Pre: bikeId != null.
     * @param time the current system time in minutes. Pre: lastUpdate >= 0.
     */
    public Bike(String bikeId, int time){
        this.bikeId = bikeId;
        this.lastUpdate = time;
        batteryLevel = FULL_BATTERY;
        docked = true;

    }
    /**
     * Returns this bike's unique identifier.
     * @return the bikeId.
     */
    public String getBikeId(){
        return bikeId;
    }

    public int getBattery(int time){
        return Math.min(this.batteryLevel+ (time-this.lastUpdate), FULL_BATTERY);
    }

    private int batteryDown(int time){
        return Math.max(this.batteryLevel - (time-this.lastUpdate)/MINUTES_PER_BATTERY_UNIT, MIN_BATTERY);
    }

    public boolean canBeUnlocked(int time){
        return docked && this.getBattery(time) >= MIN_BATTERY_TO_USE;
    }


    public void pickUp(int time){
        batteryLevel = getBattery(time);
        lastUpdate = time;
        docked = false;//interação com a classe station, bike
    }

    public void dockBike(int time){
        batteryLevel = batteryDown(time);
        lastUpdate = time;
        docked = true;
    }

    public int compareTo(Bike other, int time){
        int result = this.getBattery(time) - other.getBattery(time);
        if(result!=0)
            return result;
        else{
            result = other.getBikeId().compareTo(this.bikeId);
            return result;
        }
    }

}
