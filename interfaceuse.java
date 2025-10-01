interface A{
    void show();
    void config(); // all methods and classes are by default public and abstract in interface
    int age = 10; // all variables are by default public static final and we can not change the value of it
}

class B implements A{
    public void show(){
        System.out.println("In show");
    }
    public void config(){
        System.out.println("In config");
    }}
public class interfaceuse {
 public static void main(String[] args) {
    A obj = new B();
    obj.show(); 
    obj.config();   

    System.out.println(A.age);
 }   
}
