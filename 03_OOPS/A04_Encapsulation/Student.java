package A04_Encapsulation;

public class Student {
    private String name;
    private int roll;
    private String ph;



    // Setter method
    public void setName(String name){
        this.name = name;
    }
    public void setRoll(int roll){
        this.roll = roll;
    }
    public void setPh(String ph){
        this.ph = ph;
    }


    // Getter method
    public String getNmae(){
        return name;
    }
    public int getRoll(){
        return roll;
    }
    public String getPh(){
        return ph;
    }
}
