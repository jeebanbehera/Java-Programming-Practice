package B05_Collections.A01_List_Interface.A02_LinkedList;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList <Integer> numbers = new LinkedList<>();   // Creating a LinkedList to store Integer values

        // Adding elements to the LinkedList
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers);

        // Adding an element at the beginning
        numbers.addFirst(5);
        // Adding an element at the Last
        numbers.addLast(40);
        System.out.println(numbers);

        System.out.println(numbers.get(2)); // Accessing the element at index 2

        numbers.remove(0); // Removing the element at index 0
        System.out.println(numbers);
    }
}
