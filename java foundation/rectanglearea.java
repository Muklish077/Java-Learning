/**
 * rectanglearea
 */
import java.util.Scanner;
public class rectanglearea {
    public static void main(String[]areg){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rectangle lentgh");
        int a = sc.nextInt();
        System.out.println("Enter rectagle width");
        int b = sc.nextInt();

        System.out.println("Rectagle area is " + a * b);
    }
}