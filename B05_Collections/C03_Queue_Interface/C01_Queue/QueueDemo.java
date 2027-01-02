package B05_Collections.C03_Queue_Interface.C01_Queue;
import java.util.Queue;
import java.util.LinkedList;

public class QueueDemo {
    public static void main(String[] args) {

        // Queue follows FIFO (First In, First Out) principle.
        // The element inserted first will be removed first.

        Queue<Integer> numbers = new LinkedList<>();

        // add() inserts elements into the Queue
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers);

        // peek() returns the front element without removing it
        System.out.println(numbers.peek());

        // poll() returns and removes the front element
        System.out.println(numbers.poll());
        
    }
}
