package B05_Collections.A01_List_Interface.A05_List_Methods;
import java.util.ArrayList;
import java.util.List;

public class methodsDemo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();


        // add()
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);


        // get()
        System.out.println(numbers.get(0));; // using index

        // set()
        System.out.println(numbers.set(0,15));

        // contains()
        System.out.println(numbers.contains(15));

        // indexOf()
        System.out.println(numbers.indexOf(30));

        // lastIndexOf()
        System.out.println(numbers.lastIndexOf(40));

        // remove()
        System.out.println(numbers.remove(1));

        // size()
        System.out.println(numbers.size());


        System.out.println(numbers);



    }
}
