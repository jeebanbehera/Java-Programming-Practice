package B05_Collections.C03_Queue_Interface.C03_LinkedList_as_Queue;

import java.util.Queue;
import java.util.LinkedList;

public class LinkedListQueueDemo {
    public static void main(String[] args) {

        // LinkedList is used as a Queue implementation.
        // Queue follows FIFO (First In, First Out) principle.
        Queue<Integer> numbers = new LinkedList<>();

        // add() inserts elements at the rear of the Queue.
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(15);
        numbers.add(25);

        System.out.println(numbers);

        // remove() OR poll() removes and returns the front element.
        System.out.println(numbers.remove());

        // peek() returns the front element without removing it.
        System.out.println(numbers.peek());

    }
}
