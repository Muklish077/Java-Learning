import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class mapdemo {
    public static void main(String args[]){
       //Map<String , Integer> number = new HashMap<>();
       Map <String , Integer > number = new TreeMap<>();
       //in treemap sorted in string level alphabetical order
        number.put("one" ,1);
        number.put("two", 2);
        number.put("three",3);
        number.put("four" , 4);
        number.put("five" , 5);

        number.remove("three")  

        // if(!number.containsKey("two")){
        //     number.put("two" , 23);
        // }

        number.putIfAbsent("two", 23);
        System.out.println(number);
        System.out.println(number.containsValue(3));
        System.out.println(number.isEmpty());

        // for(Map.Entry<String, Integer> e: number.entrySet()){
        //     System.out.println(e);

        //     System.out.println(e.getKey());
        //     System.out.println(e.getValue());
        // }

        // for(String Key: number.keySet()){
        //     System.out.println(Key);
        // }
        // for(Integer Value: number.values()){
        //     System.out.println(Value);
        // }
    }
}
