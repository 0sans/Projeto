public class UserIterator {
    private User[] topUsers;
    private int size;
    private int idx;


    public UserIterator(User[] topUsers, int size){
        this.topUsers = topUsers;
        this.size = size;
        idx = 0;
    }
    public boolean hasNext(){
        return idx < size;
    }
    public User next(){
        return topUsers[idx++];
    }

}
