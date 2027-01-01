package B05_Collections.B02_Set_Interface.B04_NavigableSet;
import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetDemo {
    public static void main(String[] args) {
        NavigableSet<Integer> set = new TreeSet<>();


        // Adding elements to the set
        set.add(10);
        set.add(50);
        set.add(30);
        set.add(20);
        set.add(40);

        System.out.println(set);

        System.out.println(set.lower(50)); // lower() - Returns the greatest element strictly less than 50
        System.out.println(set.higher(10)); // higher() - Returns the smallest element strictly greater than 10
        System.out.println(set.floor(30)); // floor() - Returns the greatest element less than or equal to 30
        System.out.println(set.ceiling(30)); // ceiling() - Returns the smallest element greater than or equal to 30
    }
}
