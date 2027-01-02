package B05_Collections.D04_Deque_Interface.D01_ArrayDeque;
import java.util.ArrayDeque;

public class ArrayDequeDemo {
    public static void main(String[] args) {

        // Creating an ArrayDeque to store Integer values
        ArrayDeque<Integer> num = new ArrayDeque<>();

        // Adding elements at the rear end
        num.add(10);
        num.add(20);
        num.add(30);
        num.add(40);

        System.out.println(num);

         // Adding an element at the front end
        num.addFirst(5);

        // Adding an element at the rear end
        num.addLast(45);
        System.out.println(num);

         // Removes and returns the first element
        System.out.println(num.pollFirst());

         // Removes and returns the last element
        System.out.println(num.pollLast());

         // Returns the first element without removing it
        System.out.println(num.peekFirst());

        // Returns the last element without removing it
        System.out.println(num.peekLast());

        System.out.println(num);
    }
}
