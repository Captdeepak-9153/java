package Question;

interface Animal {

    void canwalk();
    void canSwim();
    void canFly();
    
}

class Dog implements Animal {
    public void canwalk(){
        System.out.println("Dog can walk");
    }
    public void canSwim(){
        System.out.println("Dog can swim also");
    }
    public void canFly(){
        System.out.println("can not fly");
    }
}
public class Praticeoops {
    public static void main(String[] args) {
        
       Animal dog = new Dog();
       dog.canFly();
       dog.canSwim();
       dog.canwalk();
    }
}
