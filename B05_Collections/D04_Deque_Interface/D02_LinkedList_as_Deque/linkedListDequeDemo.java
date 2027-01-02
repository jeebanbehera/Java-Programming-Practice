package B05_Collections.D04_Deque_Interface.D02_LinkedList_as_Deque;
import java.util.Deque;
import java.util.LinkedList;

public class linkedListDequeDemo {
    public static void main(String[] args) {

        // Creating a Deque using LinkedList
        Deque<Integer> num = new LinkedList<>();

        // Adding elements at the rear end
        num.add(10);
        num.add(20);
        num.add(30);

        // Displaying the Deque
        System.out.println(num);

         // Adding an element at the front
        num.addFirst(5);

        // Adding an element at the rear
        num.addLast(35);

        // Displaying the Deque after insertion
        System.out.println(num);

         // Removes and returns the first element
        System.out.println(num.pollFirst());

        // Removes and returns the last element
        System.out.println(num.pollLast());

         // Returns the first element without removing it
        System.out.println(num.peekFirst());

        // Returns the last element without removing it
        System.out.println(num.peekLast());

        // Displaying the final Deque
        System.out.println(num);
    }
}
