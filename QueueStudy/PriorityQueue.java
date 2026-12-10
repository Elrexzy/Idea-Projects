import java.util.Collections;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
public class  QueueStudy{
    public static void main(String[] args) {

        Queue<Double> queue = new PriorityQueue<>(Collections.reverseOrder());

        queue.offer(4.3);
        queue.offer(3.5);
        queue.offer(2.5);
        queue.offer(5.0);

        while(!queue.isEmpty()) {
            System.out.println(queue.poll());

        }


    }
}






