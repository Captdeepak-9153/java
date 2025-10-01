class mobile {
    String brand;
    int price;
    static String name; //static variables 
    public void show(){
        System.out.println(brand + ": " + price  + " : " + name);
    }
    public static void show1(mobile obj){
       // System.out.println(brand + ": " + price  + " : " + name); //here i can not used any nonstatic variable to print as it will give me error 
       System.out.println(name);
       System.out.println(obj.brand + ": " + obj.price  + " : " + name); //taking the object reference to access the nonstatic method
    }
}



public class statics {

    public static void main(String[] args) {
        mobile obj1 = new mobile();
        mobile obj2 = new mobile();
        obj1.brand="nokia";
        obj2.brand="samsung";
        obj1.price =450000;
        obj2.price=800000;
        //obj1.name="nokia1300";//it will give error as static variable should be accessed by class itself no object ❌ for that we have to use this
        mobile.name="nokia1300 ";
        //obj2.name ="galaxy1200" ;
         mobile.name="samrtphone";
        obj1.show();
        obj2.show();
        //obj1.show1();//as we can not call static method using object
        mobile.show1();
        //Inorder to use nonstatic variable inside the static method we have to pass object refernce from calling and also we have to recieve that object refference and used that into our static method to access non static
        mobile.show1(obj1);

    }
}