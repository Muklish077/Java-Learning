import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class priorityqueuedemo {
    public static void main (String args[]){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        //comparartor use to change the priority reverseorder change the priority to min to max.

        pq.offer(40);
        pq.offer(24);
        pq.offer(50);
        pq.offer(27);

        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq.peek());
    }
}
