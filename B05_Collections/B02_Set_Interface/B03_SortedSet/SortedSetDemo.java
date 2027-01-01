package B05_Collections.B02_Set_Interface.B03_SortedSet;
import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetDemo {
    public static void main(String[] args) {
        SortedSet<Integer> set = new TreeSet<>();


        // add() - Adds elements to the set
        // Automatically stores elements in ascending order
        set.add(10);
        set.add(50);
        set.add(30);
        set.add(40);
        set.add(20);
        System.out.println(set);

        System.out.println(set.first());  // first() - Returns the smallest element
        System.out.println(set.last());  // last() - Returns the largest element
        System.out.println(set.subSet(10, 20));  // subSet() - Returns elements from 10 (inclusive)  // to 20 (exclusive)
        
        System.out.println(set.headSet(1));  // headSet() - Returns elements smaller than 1
        System.out.println(set.tailSet(2)); // tailSet() - Returns elements greater than  // or equal to 2
                                            

        System.out.println(set);

    }
}
