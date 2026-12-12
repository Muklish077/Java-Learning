class Student{
String  name ;
int  age;
public void printInfo(){
    System.out.println(this.name);
    System.out.println(this.age);
}//non perameter
Student(Student s2){
    System.out.println("student details");
    this.name =s2.name;
    this.age = s2.age;
}
Student(){

}
}
public class constactor {
    
    public static void main(String args[]){
        Student s1 = new Student();

        s1.name ="Muklish";
         s1.age = 20;
         Student s2 = new Student(s1);
         s1.printInfo();

    } 
}
