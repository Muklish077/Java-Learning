
class Student {
    String name ;
    static String school;
    public void Details(){
        System.out.println("School name :" + Student.school + "\n"+ "Name :"+ this.name);
    }
}
public class examplestatic {
    public static void main (String args []){
        Student.school = "tsa";
        Student s1 = new Student();
        s1.name = "muklish";
        s1.Details();

    }
}
