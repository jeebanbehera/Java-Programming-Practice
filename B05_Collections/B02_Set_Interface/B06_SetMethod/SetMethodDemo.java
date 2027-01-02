package B05_Collections.B02_Set_Interface.B06_SetMethod;
import java.util.HashSet;

public class SetMethodDemo {
    public static void main(String[] args) {
        // Creating a HashSet to store Integer values
        HashSet<Integer> numbers = new HashSet<>();

        // add() - Adds elements to the HashSet
        numbers.add(10);
        numbers.add(20);
        numbers.add(40);
        numbers.add(50);
        numbers.add(30);

         // Printing all elements (HashSet does not maintain insertion order)
        System.out.println(numbers);

        // remove() - Removes the specified element and returns true if successful
        System.out.println(numbers.remove(10));

        // contains() - Checks whether the specified element exists
        System.out.println(numbers.contains(30));

         // size() - Returns the total number of elements
        System.out.println(numbers.size());

         // isEmpty() - Checks whether the HashSet is empty
        System.out.println(numbers.isEmpty());

    }
}
