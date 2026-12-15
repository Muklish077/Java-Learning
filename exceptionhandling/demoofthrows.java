package exceptionHandling;

public class demoofthrows {
    public static void main(String args[]){

        int a[] = new int [5];

        try{
            getNumberFromArray(a);
        }catch (Exception e){
            System.out.println("catch the exception" + e.getMessage());
        
        }
    }
    static int getNumberFromArray(int a[]) throws ArithmeticException{
        return a[8];
    }
}
