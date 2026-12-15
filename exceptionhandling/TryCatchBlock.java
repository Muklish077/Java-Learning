package exceptionHandling;


public class TryCatchBlock {
    public static void main(String[] args) {

        System.out.println("hello guys");
        try {
            int a = 10 / 0;
            System.out.println(a);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}