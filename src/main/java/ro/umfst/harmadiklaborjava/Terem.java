
package ro.umfst.harmadiklaborjava;

public class Terem {
    
    private String floor;
    private int roomNumber;
      
    public Terem(String floor,int roomNumber){
        this.floor = floor;
        this.roomNumber = roomNumber;
    }
    
public String getFloor(){
    return floor;
}

public int getRoomNumber(){
    return roomNumber;
}
}