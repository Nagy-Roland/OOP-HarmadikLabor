
package ro.umfst.harmadiklaborjava;

public class Orarend {
    
    private String teacher;
    private String material;
    private int studentGroup;
    
    public Orarend(){}
    
    public Orarend(String floor,int roomNumber,String teacher,String material,int studentGroup){
       
        this.teacher = teacher;
        this.material = material;
        this.studentGroup = studentGroup;
}

public String getTeacher() {
        return teacher;
}

public String getMaterial() {
        return material;
}
 
public int getStudentGroup() {
        return studentGroup;
}
}