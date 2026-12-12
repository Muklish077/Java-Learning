public class conditional {
    public static void main (String[]args){
        int age = 20;
        // if (age >= 18 ){
        //     System.out.println("your valid for voiting" );
        // }else if (age == 20){
        //     System.out.println("your in my age ");

        // }else{
        //     System.out.println("your invalid");
        // }

        String signal = "Blue";
        if(signal.equals("Red")){
            System.out.println("stop");
        }
        else if (signal.equals("Yellow")){
              System.out.println("ready");
        }
        else if (signal.equals("Green")){
              System.out.println("Go");
        }
        else{
              System.out.println("invalid");
        }
    }
    
}
