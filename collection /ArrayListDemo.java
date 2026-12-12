import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class ArrayListDemo {
    public static void main (String []args){
         ArrayList<Integer> list = new ArrayList<>(); // for Array likedlist everthing is same only change new LinkedList<>()
         list.add(20);
         list.add(30);
         list.add(40);
         list.add(60);
         list.add(80);
         System.out.println(list);
        // list.add(50);
        // System.out.println(list);
        // list.add(1,60);
        // System.out.println(list);
        // ArrayList<Integer> newlist = new ArrayList<>();
        // newlist.add(12);
        // newlist.add(15);
        // list.addAll(newlist);
        // System.out.println(list.get(1));
        // list.remove(1);
        // list.remove(Integer.valueOf(20));
        // list.clear(); //remove all element from list 
        // list.set(0, 50);
        // System.out.println(list);
        // System.out.println(list.contains(500));
        for(int i = 0; i < list.size() ; i++){
            System.out.println("the element :" + list.get(i));
        }
        for(Integer element: list){
            System.out.println("foreach element:" + element);
        }

        Iterator<Integer> it = list.iterator();
        while (it.hasNext()){
            System.out.println("Iterator " + it.next());
        }
    }
}
