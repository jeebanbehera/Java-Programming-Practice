package B05_Collections.A01_List_Interface.A01_ArrayList;
import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers.get(1)); // Accessing the element at index 1

        numbers.set(2, 40); // Updating the element at index 2 from 30 to 40

        System.out.println(numbers);

        System.out.println(numbers.size()); // Getting the total number of elements
        System.out.println(numbers.indexOf(20)); // Finding the first occurrence of 20
        System.out.println(numbers.lastIndexOf(20)); // Finding the last occurrence of 20
        System.out.println(numbers);

    }
}
