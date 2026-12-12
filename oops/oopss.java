

class Pen{
    String color;
    String type;

    public void write(){
        System.out.println("write something");
    }

        public void PrintColor(){
            System.out.println(this.color);
        }
    
          }      class Student{
            String name ;
            int age ;
        
            public void printInfo(){
                System.out.println("name :" + this.name);
                System.out.println("age :" + this.age);
            }
            //constructor : this are non parameter .
        Student(){
            System.out.println("Student details");
        }
}
public class oopss {
    public static void main (String args[]){
    //      Pen pen1 =new Pen();
    //     pen1.color = "blue";
    //     pen1.type = "gel";
    //   pen1.write();
    //   Pen pen2 =new Pen();
    //   pen2.color = "black";
    //   pen2.type = "ball";
    //   pen1.PrintColor();
    //   pen2.PrintColor();
    Student s1 = new Student();
    s1.name = "Muklish";
    s1.age = 20;
    s1.printInfo();


    }
    
}