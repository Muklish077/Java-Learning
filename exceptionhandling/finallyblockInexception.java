package exceptionHandling;


public class finallyblockInexception {
    public static void main ( String args []){
        int a[] = new int [5];

        System.out.println("hello world");

        try{
           // System.out.println(a[8]);
           System.out.println(a[3]);
        }catch (Exception e){
            System.out.println("Exception handle ");
        }finally{
            System.out.println("i will run always ");
//finally block use one time only and it run always but if System.exit()  use , exception occure in finally block and death of thread then it not run.
        }

        System.out.println("bye world");
    }
}
