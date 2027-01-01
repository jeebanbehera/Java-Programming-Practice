package B05_Collections.A01_List_Interface.A03_Vector;
import java.util.Vector;

public class demoVector {
    public static void main(String[] args) {
        Vector<Integer> numbers = new Vector<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers);
        
        numbers.addFirst(5);
        numbers.addLast(35);
        numbers.remove(2);
        System.out.println(numbers);

    }
}
