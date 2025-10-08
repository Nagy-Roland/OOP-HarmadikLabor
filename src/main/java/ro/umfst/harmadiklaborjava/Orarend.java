
package ro.umfst.harmadiklaborjava;

public class Orarend extends Terem{
    
    boolean greenWeek;
    boolean specialOccasion;
    
    public Orarend(String floor,int roomNumber,boolean greenWeek,boolean specialOccasion){
        super(floor,roomNumber);
        this.greenWeek = greenWeek;
        this.specialOccasion = specialOccasion;
}

public boolean isGreenWeek() {
        return greenWeek;
}

public boolean isSpecialOccasion() {
        return specialOccasion;
}
    
}