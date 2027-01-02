package B05_Collections.C03_Queue_Interface.C02_PriorityQueue;
import java.util.PriorityQueue;

public class PriorityQueueDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> num = new PriorityQueue<>();

        num.add(20);
        num.add(10);
        num.add(35);
        num.add(23);
        num.add(40);

        System.out.println(num);

        // Returns the highest-priority element without removing it
        System.out.println(num.peek());


        // Removes and returns the highest-priority element
        System.out.println(num.poll());
        System.out.println(num.poll());
        System.out.println(num.poll());
    }
}
