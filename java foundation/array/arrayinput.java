import java.util.Scanner;
public class arrayinput {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];

        for(int i=0; i<marks.length;i++){
            System.out.println("enter marks :");
            marks[i] = sc.nextInt();
            
        }
        System.out.println("\nmarks");
        for(int i=0; i<marks.length;i++){
            System.out.println(marks[i]);
        }   
    }
}
