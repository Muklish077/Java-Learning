import java.util.HashSet;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class setDemo {
    public static void main (String args []){

      //  Set <Integer> set = new HashSet<>();
        //in hashset element add in randome order

        // Set <Integer> set = new LinkedHashSet<>();
        //in linkedhashset element add in given order 

        //Set <Integer> set = new TreeSet<>();
//in treeset element add in sorted order 
        // set.add(30);
        // set.add(20);
        // set.add(13);
        // set.add(25);
        // set.add(15);

        // set.remove(13);
        // System.out.println(set);

        // System.out.println(set.contains(20));
        // System.out.println(set.size());
        // System.out.println(set.isEmpty());
        // set.clear();
        // System.out.println(set);

        Set<Student> student = new HashSet<>();
        student.add(new Student("rahul", 1));
        student.add(new Student ("muklish", 2));
        student.add(new Student("bob", 3));
        student.add(new Student("alex" ,4));
        student.add(new Student ("anuj",2));

        System.out.println(student);
    }
}
