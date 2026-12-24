package A03_This_Keyword;

public class ThisKeyword {
    String name;
    int age;
    int marks;


    public ThisKeyword(String name, int age, int marks){
        this.name = name; // thiskeyword  access the immidiate basis variable insight constructure 
        this.age = age; // thiskeyword  access the immidiate basis variable insight constructure 
        this.marks = marks; // thiskeyword  access the immidiate basis variable insight constructure 
    }


    public void Display(){
        System.out.println("Name : " + name  + ", Age : " + age + ", Marks : " + marks );
    }
}
