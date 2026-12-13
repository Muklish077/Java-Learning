import java.util.ArrayDeque;

public class ArrayDequedemo {
    public static void main (String args[]){
        ArrayDeque<Integer>adq = new ArrayDeque<>();
        adq.offer(23);
        adq.offerFirst(30);// shift the element to the first 
        adq.offerLast(25);// same as offer 
        adq.offer(40);
        System.out.println(adq);

        System.out.println(adq.peek());
        System.out.println(adq.peekFirst());
        System.out.println(adq.peekLast());

        System.out.println(adq.poll());
        System.out.println("poll() :" + adq);

        System.out.println(adq.pollFirst());
        System.out.println("pollFirst() :"  +    adq);
        
        System.out.println(adq.pollLast());
        System.out.println("pollLast() :" + adq);
    }
}
