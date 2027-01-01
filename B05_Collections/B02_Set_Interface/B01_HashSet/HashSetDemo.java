package B05_Collections.B02_Set_Interface.B01_HashSet;
import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        // Creating a HashSet to store Integer values
        HashSet<Integer> set = new HashSet<>();

        // add() - Adding elements into HashSet
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // Duplicate value is not allowed
        
        // Printing all elements (insertion order is not guaranteed)
        System.out.println(set);


         // contains() - Checking whether an element exists
        System.out.println(set.contains(30));


        // Enhanced for loop - Iterating through HashSet elements
        for(int x : set){
            System.out.println(x);
        }
    }
}
