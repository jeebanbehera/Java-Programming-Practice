package B05_Collections.A01_List_Interface.A04_Stack;
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> numbers = new Stack<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers.peek()); // Returns the top element
        System.out.println(numbers.pop());  // Removes the top element
        System.out.println(numbers);
    }
}
