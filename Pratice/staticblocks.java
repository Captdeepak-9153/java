
class mobile {
    String brand;
    int price;
    static String name; //static variables 
    public void show(){
        System.out.println(brand + ": " + price  + " : " + name);
    }
}

public class staticblocks {
    public static void main(String[] args) {
          mobile obj1 = new mobile();
          obj1.brand="nokia";
           obj1.price =450000;
           mobile.name="samrtphone";
    }
}
