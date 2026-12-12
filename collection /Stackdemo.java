import java.util.Stack;

public class Stackdemo {
    public static void main(String args []){
        Stack<String> animal = new Stack<>();
        animal.push("lion");
        animal.push("horse");
        animal.push("cat");
        animal.push("dog");

        System.out.println("stake:" + animal);
        animal.pop();
        System.out.println("stake:" + animal);
        System.out.println(animal.peek());
        System.out.println("stake:" + animal);
    }
}
