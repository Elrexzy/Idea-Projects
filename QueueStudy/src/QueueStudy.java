import java.util.Collections;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
public class  QueueStudy {
    public static void main(String[] args) {

        Queue<String> queue = new PriorityQueue<>();

        queue.offer("Rexzy");
        queue.offer("Iyin");
        queue.offer("Seun");
        queue.offer("GL");

        String name = queue.poll();
        System.out.println(name);
        System.out.println(queue.contains("Williams"));

        System.out.println(queue.peek());
        System.out.println(queue);

    }
}

