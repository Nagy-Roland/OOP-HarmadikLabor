
package ro.umfst.harmadiklaborjava;
import java.util.ArrayList;

public class Terem {
    
    private String floor;
    private int roomNumber;
    private ArrayList<Orarend> orarend = new ArrayList<>();
    
    public Terem(){}
    
    public Terem(String floor,int roomNumber,ArrayList<Orarend>orarend){
        this.floor = floor;
        this.roomNumber = roomNumber;
        this.orarend = orarend;
    }
    
public String getFloor(){
    return floor;
}

public int getRoomNumber(){
    return roomNumber;
}

public ArrayList<Orarend> getOrarend(){
    return orarend;
}


}