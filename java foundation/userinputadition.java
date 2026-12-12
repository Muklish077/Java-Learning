import java.util.Scanner;
public class userinputadition {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first value");
        int a = sc.nextInt();
        System.out.println("Enter second value");
        int b = sc.nextInt();

        System.out.println(a + b);
    }
}
