package B05_Collections.B02_Set_Interface.B02_LinkedHashSet;
import java.util.LinkedHashSet;

public class LinkedHashSetDemo {
    public static void main(String[] args) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10);

        System.out.println(set);

        System.out.println(set.contains(20));

        for(int x : set){
            System.out.println(x);
        }
    }
}
