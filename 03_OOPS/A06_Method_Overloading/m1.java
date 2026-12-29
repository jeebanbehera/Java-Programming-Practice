package A06_Method_Overloading;

public class m1 {
    String name;
    int roll;

    // Method with no parameters
    public void student(){
        System.out.println("Hii i'm Student");
    }

    // Method overloading with one String parameter
    public void student(String name){
        System.out.println(this.name = name); // Assigning local parameter to instance variable
    }

    // Method overloading with two parameters (String and int)
    public void student(String name, int roll){
        System.out.println(this.name = name); // Assigning student name
        System.out.println(this.roll = roll); // Assigning student roll number
        
    }
}
