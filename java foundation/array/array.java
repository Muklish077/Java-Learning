public class array {
    public static void main (String[]args){
        int[] marks = {80 , 90 , 69 , 89 ,95 };

        System.out.println(marks[0]);
        marks[1]=100;
        System.out.println(marks[1]);
        System.out.println(marks.length);

        for (int i = 0; i<marks.length;i++){
            System.out.println(marks[i]);
        }
    }
    
}
