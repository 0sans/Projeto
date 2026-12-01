/**
 * @author Nathan Pinto
 * @author Yeva Tarasova
 *
 */
public class Station {
    private String nameStation;
    private int capacity;
    private int occupied;
    private Bike[] bike;

    //vetor: organizar, atualizar a bateria pelo tempo, adicionar bike

    public Station(String nameStation, int capacity){
        this.nameStation = nameStation;
        this.capacity = capacity;
        bike = new Bike[capacity];
        occupied = 0;
    }

    public void addBike(Bike bike){
        this.bike[occupied++] = bike;
    }
    public void sortBikes(int time){
        for(int i =0; i<occupied; i++){
            int minIdx = i;
            for(int j = i+1; j<occupied-1; j++){
                if(bike[j].compareTo(bike[minIdx], time)>0)
                    minIdx=j;
            }
            Bike tmp = bike[i];
            bike[i] = bike[minIdx];
            bike[minIdx] = tmp;
        }
    }
    public BikeIterator sortedIterator(int time){
        sortBikes(time);
        Bike[] aux = bike;
        for(int i =0; i<occupied;i++){
            aux[i] = bike[i];
        }
        return new BikeIterator(aux, occupied);
    }
    public Bike getBestBike(){
        return bike[0];
    }

    public void removeBikeStation(){
        for (int i = 1; i < occupied; i++) {
            bike[i - 1] = bike[i];
        }
            occupied--;
    }

    public String getNameStation(){
        return this.nameStation;
    }

    public int getOcupiedPosStation(){
        return this.occupied;
    }

    public int getCapacity(){
        return this.capacity;
    }
}
