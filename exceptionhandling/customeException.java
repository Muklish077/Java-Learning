package exceptionHandling;

import java.util.Scanner;

public class customeException {
    public static void main (String args []){
        Scanner sc = new Scanner(System.in) ;
        System.out.println("enter your age");
     try{   
        int age = sc.nextInt();
        if (age > 100){
            throw new MyException("age is greater than 100");
        }
     }catch (Exception e){
        System.out.println(e);
     }
    }
}
class MyException extends Exception{
    public MyException (String message){
        super(message);
    }
}
