
package ro.umfst.harmadiklaborjava;
import java.util.ArrayList;

public class Tanar {
    
    private String firstName;
    private String lastName;
    private int age;
    private ArrayList<Terem> termek = new ArrayList<>();

    public Tanar(){}
    
    public Tanar(String firstName,String lastName,int age,ArrayList<Terem>termek){
        
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.termek = termek;   
        
    }
    
public String getFirstName(){
    return firstName;
}

public String getLastName(){
    return lastName;
}

public int getAge(){
    return age;
}

public ArrayList<Terem> getTermek(){
    return termek;
}

}