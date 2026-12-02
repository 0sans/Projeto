/**
 * @author Nathan Pinto
 * @author Yeva Tarasova
 */


import java.util.Scanner;
public class Main {

    private static final int ONE = 1;
    private static final double HUNDRED_ONE_DECIMAL = 100.0;

    //COMMANDS
    private static final String CMD_EXIT = "exit";
    private static final String CMD_INSTALL = "install";
    private static final String CMD_ADD = "add";
    private static final String CMD_REGISTER = "register";
    private static final String CMD_PICKUP = "pickup";
    private static final String CMD_RETURN = "return";
    private static final String CMD_STATION = "station";
    private static final String CMD_PAY = "pay";
    private static final String CMD_TOP = "top";

    private static final String MSG_EXIT = "Application exited.";
    private static final String MSG_INVALID_COMMAND = "Invalid command.";
    private static final String MSG_STATION_EXISTS = "Station %s already exists.%n";
    private static final String MSG_STATION_INSTALL = "Station %s is available with %d docking stations.%n";
    private static final String MSG_STATION_INVALID_CAPACITY = "Station %s cannot be created with %d docking stations.%n";
    private static final String MSG_STATION_NOT_FOUND = "Station %s not found.%n";
    private static final String MSG_BIKE_EXISTS = "Bike %s already exists.%n";
    private static final String MSG_NO_DOCKS = "Station %s does not have available docks.%n";
    private static final String MSG_ADD_BIKE = "Station %s now has bike %s in one of its docking stations.%n";
    private static final String MSG_USER_ALREADY_REGISTERED = "User %s already registered.%n";
    private static final String MSG_USER_REGISTER = "User %s successfully registered with balance %.2f euros.%n";
    private static final String MSG_USER_NOT_REGISTERED = "User %s not registered.%n";
    private static final String MSG_USER_ALREADY_RIDING = "User %s already riding.%n";
    private static final String MSG_USER_NOT_RIDING = "User %s is not riding.%n";
    private static final String MSG_INSUFFICIENT_BALANCE = "Insufficient balance.%n";
    private static final String MSG_BIKE_UNLOCKED = "Bike %s unlocked.%n";
    private static final String MSG_STATION_FULL = "Station %s is full.%n";
    private static final String MSG_BIKE_RETURNED = "Bike returned. Cost: %.2f euros.%n";
    private static final String MSG_NO_BIKES_STATION = "Station %s has no bikes.%n";
    private static final String MSG_NO_BIKES_AVAILABLE= "No bike available.%n";
    private static final String MSG_BIKE_STATUS = "%s, %d%%.%n";
    private static final String MSG_STATION_STATUS = "%s: %d/%d docks occupied.%n";
    private static final String MSG_INVALID_AMOUNT = "Invalid amount %.2f euros.%n";
    private static final String MSG_BALANCE = "%s has a balance of %.2f euros.%n";
    private static final String MSG_NO_TRIPS = "No trips registered.%n";
    private static final String MSG_TOP = "%s, %d, %d minutes.%n";

    private static void processInstall(Scanner in, Gira gira){
        String nameStation = in.next();
        int capacity = in.nextInt();
        if(gira.hasStation(nameStation))
            System.out.printf(MSG_STATION_EXISTS, nameStation);
        else if( capacity < ONE)
            System.out.printf(MSG_STATION_INVALID_CAPACITY,nameStation, capacity);
        else{
            gira.installStation(nameStation , capacity);
            System.out.printf(MSG_STATION_INSTALL,nameStation , capacity);
        }
    }
    private static void processAdd(Scanner in, Gira gira){
        String idBike = in.next();
        String nameStation = in.next();
        if(gira.hasBike(idBike))
            System.out.printf(MSG_BIKE_EXISTS, idBike);
        else if(!gira.hasStation(nameStation))
            System.out.printf(MSG_STATION_NOT_FOUND, nameStation);
        else if(gira.isStationFull(nameStation))
            System.out.printf(MSG_NO_DOCKS, nameStation);
        else {
            gira.installBike(nameStation, idBike);
            System.out.printf(MSG_ADD_BIKE, nameStation, idBike);
        }
    }
    private static void processRegister(Scanner in, Gira gira){
        String nameUser = in.next();
        int balance = in.nextInt();
        if(gira.hasUser(nameUser))
            System.out.printf(MSG_USER_ALREADY_REGISTERED, nameUser);
        else {
            if(balance < 0)
                balance = 0;
            gira.addUser(nameUser, balance);
            System.out.printf(MSG_USER_REGISTER,nameUser, balance / HUNDRED_ONE_DECIMAL);
        }
    }
    private static void processPickup(Scanner in, Gira gira){
        String nameUser = in.next();
        String nameStation = in.next();
        int timestamp = in.nextInt();
        if(!gira.hasUser(nameUser))//usuario nao existe
            System.out.printf(MSG_USER_NOT_REGISTERED, nameUser);
        else if(!gira.hasStation(nameStation))//estação não existe
            System.out.printf(MSG_STATION_NOT_FOUND, nameStation);
        else if(gira.isRiding(nameUser))//usuário ja na bicicleta
            System.out.printf(MSG_USER_ALREADY_RIDING, nameUser);
        else if(gira.hasInsufficientBalance(nameUser))// fazer boolean disso no user
            System.out.printf(MSG_INSUFFICIENT_BALANCE);
        else{

            if(!gira.canBePickUp(nameStation, timestamp))//boolean se a bicicleta pode ser levantada
                System.out.printf(MSG_NO_BIKES_AVAILABLE);
            else{
                String bikeId = gira.getBestBikeId(nameStation, timestamp);
                gira.pickUp(nameStation, nameUser, timestamp);
                System.out.printf(MSG_BIKE_UNLOCKED, bikeId);//metodo que da o nome do id
                //metodo que atualiza docked para false, lastupdate para time, inicia trip no user,desconta ja 100 centimos no user
                //apaga posição do vetor de bicicleta da estação
            }

        }
    }
    private static void processReturn(Scanner in, Gira gira){
        String nameUser = in.next();
        String nameStation = in.next();
        int timestamp = in.nextInt();
        if(!gira.hasUser(nameUser))
            System.out.printf(MSG_USER_NOT_REGISTERED, nameUser);
        else if(!gira.hasStation(nameStation))
            System.out.printf(MSG_STATION_NOT_FOUND, nameStation);
        else if(!gira.isRiding(nameUser))
            System.out.printf(MSG_USER_NOT_RIDING,nameUser);
        else if(gira.isStationFull(nameStation))
            System.out.printf(MSG_STATION_FULL, nameStation);
        else{
            double cost = gira.getCost(nameUser, timestamp);
            gira.returnBike(nameUser, nameStation, timestamp);
            System.out.printf(MSG_BIKE_RETURNED, cost);
        }

    }
    private static void processStation(Scanner in, Gira gira) {
        String nameStation = in.next();
        int timestamp = in.nextInt();
        if(!gira.hasStation(nameStation))
            System.out.printf(MSG_STATION_NOT_FOUND, nameStation);
        else if(!gira.hasBikeAtStation(nameStation))
            System.out.printf(MSG_NO_BIKES_STATION, nameStation);
        else{
            int occupied = gira.getOccupiedDocks(nameStation);
            int capacity =  gira.getCapacity(nameStation);
            System.out.printf(MSG_STATION_STATUS, nameStation, occupied,capacity);
            BikeIterator it = gira.getStation(nameStation).sortedIterator(timestamp);
            while(it.hasNext()){
                Bike bike = it.next();
                System.out.printf(MSG_BIKE_STATUS, bike.getBikeId(), bike.getBattery(timestamp));
            }
        }
    }
    private static void processPay(Scanner in, Gira gira){
        String nameUser = in.next();
        int cost = in.nextInt();
        if(!gira.hasUser(nameUser))
            System.out.printf(MSG_USER_NOT_REGISTERED, nameUser);
        else if(cost <= 0)
            System.out.printf(MSG_INVALID_AMOUNT, cost / HUNDRED_ONE_DECIMAL);
        else{
            gira.pay(nameUser, cost);
            double balance = gira.getBalanceEuro(nameUser);
            System.out.printf(MSG_BALANCE, nameUser, balance);
        }

    }

    private static void processTop(Gira gira){
        if(gira.findMaxTrips() == 0)
            System.out.printf(MSG_NO_TRIPS);
        else{
            UserIterator it = gira.sortedIterator();
            while(it.hasNext()){
                User user =it.next();
                System.out.printf(MSG_TOP, user.getUserName(), user.getNumTrips(),
                         user.getTotalTime());
            }
        }
    }
    private static void processExit(){
        System.out.println(MSG_EXIT);
    }

    private static void executeOperations(Scanner in, Gira gira){
        String option;
        do{
            option = in.next();
            switch (option) {
                case CMD_INSTALL -> processInstall(in, gira);
                case CMD_ADD -> processAdd(in, gira);
                case CMD_REGISTER -> processRegister(in, gira);
                case CMD_PICKUP -> processPickup(in, gira);
                case CMD_RETURN -> processReturn(in, gira);
                case CMD_STATION -> processStation(in, gira);
                case CMD_PAY -> processPay(in, gira);
                case CMD_TOP -> processTop(gira);
                case CMD_EXIT -> processExit();
                default -> {
                    System.out.println(MSG_INVALID_COMMAND);
                    in.nextLine();
                }
            }
        }while(!option.equals(CMD_EXIT));
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        Gira gira = new Gira();
        executeOperations(in, gira);
        in.close();
    }
}