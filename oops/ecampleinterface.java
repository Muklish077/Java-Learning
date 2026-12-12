
interface Animal{
    int eyes = 2;
    void walk();
}
class Horse implements Animal{
    public void walk(){
        System.out.println("walk in 4 legs");
    }
}
public class ecampleinterface {
    public static void main (String args[]){
        Horse h1 = new Horse();
        h1.walk();
    }
    
}
