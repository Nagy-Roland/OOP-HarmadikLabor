
package ro.umfst.harmadiklaborjava;
import java.util.Scanner;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class Harmadiklaborjava {

    public static void main(String[] args){
       try{
       ObjectMapper mapper = new ObjectMapper();
       InputStream inputStream = Harmadiklaborjava.class.getClassLoader().getResourceAsStream("newjson.json");
       
         if (inputStream == null) {
                System.out.println("JSON file not found in resources!");
                return;
            }

            
            Iskola iskola = mapper.readValue(inputStream, Iskola.class);   
            
           
       
       }catch (Exception error) {
            System.out.print("error");
        }
    }
}
