
package ro.umfst.harmadiklaborjava;
import java.util.Scanner;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class Harmadiklaborjava {

    public static void main(String[] args){
       try
       {
       ObjectMapper mapper = new ObjectMapper();
       InputStream inputStream = Harmadiklaborjava.class.getClassLoader().getResourceAsStream("newjson.json");
       
         if (inputStream == null) {
                System.out.println("JSON file not found in resources!");
                return;
            }

            
            Iskola iskola = mapper.readValue(inputStream, Iskola.class); 
            
            System.out.println("School Name = " + iskola.getSchoolName());
            System.out.println("School Number = " + iskola.getSchoolNumber()); 
            
             for (Tanar tanar : iskola.getTanarok()) {
                System.out.println("\nTeacher: " + tanar.getFirstName() + " " + tanar.getLastName());
                System.out.println("  Age: " + tanar.getAge());

                
                for (Terem terem : tanar.getTermek()) {
                    System.out.println("    Room: Floor " + terem.getFloor() + ", Number " + terem.getRoomNumber());

                    
                    
                        for (Orarend o : terem.getOrarend()) {
                            System.out.println("      Schedule: " + o.getMaterial() + ", Group: " + o.getStudentGroup());
                        }
                    
                }
            }
            
       
       }catch (Exception error) {
            System.out.print("error");
        }
    }
}
