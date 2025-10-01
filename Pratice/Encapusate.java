class Human {
    private int age;
    private String name; 

    public Human(String name,int age){
        this.name=name;
        this.age=age;
        System.out.println("in the constructor");
    }
    
    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
       this.name=name;
    }
    public void setAge(int age){
        this.age=age; //This is a keyword which hold Actual object address
    }
    
} 


public class Encapusate {
    public static void main(String[] args) {
        Human obj1 = new Human("deepak",23);
        // obj1.setName("deepak");
        // obj1.setAge(22);
        System.out.println("That human name is " + obj1.getName());
        System.out.println("That human age is " + obj1.getAge());
    }
}
