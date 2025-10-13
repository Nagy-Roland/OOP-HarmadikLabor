
package ro.umfst.harmadiklaborjava;
import java.util.ArrayList;

public class Iskola {
    
    private String schoolName;
    private int schoolNumber;
    private ArrayList<Tanar> tanarok = new ArrayList<>();  

    public Iskola(){}
    
    public Iskola(String schoolName,int schoolNumber,ArrayList<Tanar> tanarok){
        this.schoolName = schoolName;
        this.schoolNumber = schoolNumber;
        this.tanarok = tanarok;
    }

public String getSchoolName(){
    return schoolName;
}

public int getSchoolNumber(){
    return schoolNumber;
}

public void addTanar(Tanar t) {
    this.tanarok.add(t);
}

public ArrayList<Tanar> getTanarok(){
    return tanarok;
}



}