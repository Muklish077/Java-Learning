abstract class Animal {
    abstract void walk();
    Animal(){
        System.out.println("your are creating a animal");
    }
    public void eats(){
        System.out.println("animal eats");
    }

    }

class Horse extends Animal{
    Horse(){
        System.out.println("you are created horse");
    }
    public void walk(){
        System.out.println("walk in 4 legs");
    }
}
class Chicken extends Animal {
    public void walk(){
        System.out.println("wlak in 2 legs");
    }
}

public class abstraction {
    public static void main ( String args[]){
            Horse h1 = new Horse();
            h1.walk();
            h1.eats();
    }
    
}
