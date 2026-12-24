package A03_This_Keyword;

public class ThisKeyword {
    String name;
    int age;
    int marks;


    public ThisKeyword(String name, int age, int marks){
        this.name = name; // this use to access the variable insight constructure 
        this.age = age; // this use to access the variable insight constructure
        this.marks = marks; // this use to access the variable insight constructure
    }


    public void Display(){
        System.out.println("Name : " + name  + ", Age : " + age + ", Marks : " + marks );
    }
}
