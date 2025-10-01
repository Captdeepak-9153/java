class Mobile{
   private String name;
    private int price;
    String brand;


    public Mobile(){ //default constructor
        name = "Note 10";
        price = 1000;
        System.out.println("object created");
    }

    public Mobile(int price, String name){ //parameterized constructor
        this.price = price;
        this.name = name;

    }

    public void show(){
        System.out.println(brand + ":" + name + ":" + price);
    }
    // public static  void show1(Mobile m){
    //     // it is the way of using static method in nonstaic varaible
    //     System.out.println(m.brand + ":" + m.name + ":" + m.price);
    //     System.out.println("This is a static method");
    // }


    public String getname(){
        return name;
    }
    public void setname(String name){
        this.name = name;
    }
    public int getprice(){
        return price;
    }
    public void setprice(int price){
        this.price = price;
    }

}


public class staticex {
    public static void main(String[] args) {
    //     Mobile m1 = new Mobile();
    //    // Mobile m2 = new Mobile(2000, "Note 20");
    //     m1.setname("Note 10");
    //     m1.setprice(1000);   
    //     m1.brand = "Samsung";

    //     m1.show();
        // Mobile.show1(m1);
       // m2.show();
        new Mobile(); //anonymous object

    }
}
