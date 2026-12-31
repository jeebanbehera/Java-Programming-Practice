import java.io.FileReader;
import java.io.IOException;

public class checked {
    public static void main(String[] args) {
        try{
            FileReader fr = new FileReader("xyz.txt"); // Creating FileReader object to open a file
            System.out.println("Successfully open file");
            fr.close();  // Closing the file
        }
        catch(IOException e){
            System.out.println(e.getMessage()); // Handling IOException if any file operation fails
        }
    }
}
