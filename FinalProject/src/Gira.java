/**
 * @author Nathan Pinto
 * @author Yeva Tarasova
 */
public class Gira {
    //CONSTANTES
    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROW_FACT0R = 2;
    //CONSTANTES
    //VARIAVEIS DE INSTANCIA
    private User[] user;
    private Bike[] bike;
    private Station[] station;
    private int sizeStation;
    private int sizeBike;
    private int sizeUser;
    private int timestamp;
    //VARIAVEIS DE INSTANCIA

    /**
     * Construtor da classe Gira
     */
    public Gira(){
        user = new User[DEFAULT_CAPACITY];
        sizeUser = 0;
        bike = new Bike[DEFAULT_CAPACITY];
        sizeBike = 0;
        station = new Station[DEFAULT_CAPACITY];
        sizeStation = 0;
        timestamp = 0;
    }
    //METODOS DE ADICIONAR STATION
    private boolean isArrayStationFull(){
        return sizeStation == station.length;
    }
    private void growStation(){
        Station[] tmp = new Station[station.length*GROW_FACT0R];
        for(int i = 0; i<station.length;i++){
            tmp[i] = station[i];
        }
        station = tmp;
    }
    public void installStation(String nameStation, int capacity){
        if (isArrayStationFull())
            growStation();
        station[sizeStation++] = new Station(nameStation, capacity);
    }

    // METODOS DE PESQUISA DE STATION
    public boolean hasStation(String currentStation){
        int i = 0;
            while(i<sizeStation && !currentStation.equals(station[i].getNameStation())){
                i++;
            }
            return i<sizeStation;
    }

    private Station searchStation(String stationName){
        int i = 0;
        while(i<sizeStation && !stationName.equals(station[i].getNameStation())){
            i++;
        }
        return station[i];
    }
    // METODOS DE GET INFO DE STATION

    public Station getStation(String nameStation){
        Station station = searchStation(nameStation);
        return station;
    }

    public int getOccupiedDocks(String nameStation){
        return searchStation(nameStation).getOcupiedPosStation();
    }

    public int getCapacity(String nameStation){
        return searchStation(nameStation).getCapacity();
    }



    //METODOS DE ADICIONAR BIKES
    private boolean isFullBikes(){
        return sizeBike == bike.length;
    }

    private void growBikes(){
        Bike[] tmp = new Bike[GROW_FACT0R*bike.length];
        for( int i = 0 ; i < sizeBike;i++) {
            tmp[i] = bike[i];
        }
        bike = tmp;
    }
    public void installBike(String stationName, String bikeId){;
        if (isFullBikes())
            growBikes();
        bike[sizeBike] = new Bike(bikeId, timestamp);
        searchStation(stationName).addBike(bike[sizeBike]);
        sizeBike++;
    }
    //METODOS DE PESQUISA BIKE
    public boolean hasBike(String currentBikeId){
        int i = 0;
        while(i<sizeBike && !currentBikeId.equals(bike[i].getBikeId())){
            i++;
        }
        return i<sizeBike;
    }


    public boolean hasUser (String currentUser){
        int i = 0;
        while(i < sizeUser && !currentUser.equals(user[i].getUserName())){
            i++;
        }
        return i < sizeUser;
    }
    private boolean isArrayUserFull(){
        return sizeUser == user.length;
    }
    private void growUser(){
        User[] tmp = new User[GROW_FACT0R*user.length];
        for( int i = 0 ; i < sizeUser;i++) {
            tmp[i] = user[i];
        }
        user = tmp;
    }
    public void addUser(String userName , int balance){
        if(isArrayUserFull())
            growUser();
        user[sizeUser++] = new User(userName , balance);
    }

    private User searchUser(String nameUser){
        int i = 0;
        while(i<sizeUser && !nameUser.equals(user[i].getUserName())){
            i++;
        }
        return user[i];
    }

    public boolean isRiding(String nameUser){
        return searchUser(nameUser).isRiding();
    }

    public double getBalanceEuro(String nameUser){
        return (double) searchUser(nameUser).getBalance()/100.0;
    }

    /**
     *
     * @param stationName
     * @return
     * pre: hasStation = true
     */

    public boolean isStationFull(String stationName){
        return searchStation(stationName).getOcupiedPosStation() ==
                searchStation(stationName).getCapacity();
    }

    private void updateTimestamp(int time){
        timestamp = time;
    }



    public boolean hasInsufficientBalance(String nameUser){
        return !searchUser(nameUser).canPickUp();
    }

    public boolean canBePickUp(String nameStation, int time){
        Station s = searchStation(nameStation);
        if(s.getOcupiedPosStation() == 0)
            return false;
        s.sortBikes(time);
        return s.getBestBike().canBeUnlocked(time);

    }

    public void pickUp(String nameStation, String nameUser, int time){
        updateTimestamp(time);
        Station station1 = searchStation(nameStation);
        User user1 = searchUser(nameUser);
        station1.sortBikes(timestamp);
        Bike bike = station1.getBestBike();
        bike.pickUp(timestamp);
        station1.removeBikeStation();
        user1.initiateRide(timestamp, bike);
    }

    public String getBestBikeId(String nameStation, int time){
        Station s = searchStation(nameStation);
        s.sortBikes(time);
        return s.getBestBike().getBikeId();
    }

    public void returnBike(String nameUser, String nameStation, int time){
        updateTimestamp(time);
        User user = searchUser(nameUser);
        Station station = searchStation(nameStation);
        Bike bike = user.getBike();
        user.endRide(timestamp);
        bike.dockBike(timestamp);
        station.addBike(bike);
    }
    public double getCost(String nameUser, int time){
        return (double) searchUser(nameUser).getCost(time)/100;
    }

    public double pay(String nameUser,int cost){
        User user = searchUser(nameUser);
        user.addBalance(cost);
        return user.getBalance();

    }
    public boolean hasBikeAtStation(String nameStation){
        Station station = searchStation(nameStation);
        return station.getOcupiedPosStation() > 0;
    }

    private void sortUsers() {
        for(int i =0; i<sizeUser; i++){
            int minIdx = i;
            for(int j = i+1; j<sizeUser; j++){
                if(user[j].compareTo(user[minIdx])>0)
                    minIdx=j;
            }
            User tmp = user[i];
            user[i] = user[minIdx];
            user[minIdx] = tmp;
        }
    }
    public int findMaxTrips(){
        if(sizeUser>0) {
            sortUsers();
            return user[0].getNumTrips();
        }
        else
            return 0;
    }
    private int userInTop(){
        int maxTrips = findMaxTrips();
        int currentUser = 0;
        while(currentUser < sizeUser && user[currentUser].getNumTrips()==maxTrips){
            currentUser++;
        }
        return currentUser;
    }
    public UserIterator sortedIterator(){
        int size = userInTop();
        User[] aux = new User[size];
        for(int i =0; i<size;i++){
            aux[i] = user[i];
        }
        return new UserIterator(aux, size);
    }
}



