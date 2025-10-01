abstract  class Car{
    public abstract  void drive();
    public void playmusic(){
        System.out.println("Playing music");
    }
}

class WagnoR extends Car{
    
    public void drive(){
        System.out.println("WagnoR is driving");
    }
}




public class Abstractuse {
public static void main(String[] args) {
    Car obj = new WagnoR();
    obj.playmusic();
    obj.drive();
}    
}
