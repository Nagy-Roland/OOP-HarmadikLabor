
package ro.umfst.harmadiklaborjava;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class Harmadiklaborjava {

    public static void main(String[] args) throws Exception{
       
        ObjectMapper mapper = new ObjectMapper();
        Iskola school = mapper.readValue(new File("newjson.json"), Iskola.class);
          
    }
}
