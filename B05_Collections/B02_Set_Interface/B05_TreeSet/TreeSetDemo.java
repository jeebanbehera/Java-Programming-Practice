package B05_Collections.B02_Set_Interface.B05_TreeSet;
import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        
        // Creating TreeSet object
        // TreeSet automatically stores elements in ascending order
        TreeSet<Integer> set = new TreeSet<>();


        // Adding elements to the TreeSet
        set.add(10);
        set.add(50);
        set.add(30);
        set.add(40);
        set.add(20);

         // Prints all elements in ascending order
        System.out.println(set);

        // first() - Returns the smallest element
        System.out.println(set.first()); 

        // last() - Returns the largest element
        System.out.println(set.last());

         // floor() - Returns the greatest element less than or equal to 30
        System.out.println(set.floor(30));

        // ceiling() - Returns the smallest element greater than or equal to 30
        System.out.println(set.ceiling(30));

         // lower() - Returns the greatest element strictly less than 40
        System.out.println(set.lower(40));

         // ceiling() - Returns the smallest element greater than or equal to 40
        System.out.println(set.ceiling(40));
    }
}
