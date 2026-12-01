public class BikeIterator {

    private Bike[] bike;
    private int size;
    private int idx;

    public BikeIterator(Bike[] bike, int size){
        this.bike=bike;
        this.size=size;
        this.idx=0;
    }

    public boolean hasNext(){
        return idx<size;
    }
    public Bike next(){
        return bike[idx++];
    }
}
