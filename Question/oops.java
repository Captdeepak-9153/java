package Question;

class A {

   //static int a = 5; //encapsulation
   int a;
   int b=5;
   String hii = "hii";

   public A(int a,int b){
    this.a=a;
    this.b=b;
    System.out.println("IN A");
   }
   public A(){
    System.out.println("In A");
   }
    public void show() { 
        System.out.println("Hi there from A");
    }

    public int add(int a, int b) { //method overloading
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // public int geta(){
    //     return a;
    // }
    // public static void show1(A obj1){
    //     System.out.println("static variable "+a+ " non static variable "+obj1.b+obj1.hii);
    // }

}

class B extends A {
    public B(){
        super(5, 10);  // Use literal values instead of instance fields
        System.out.println("in B");
    }
    public void show() { //method overriding
        System.out.println("Hi there from B");
    }
}

public class oops {
    public static void main(String[] args) {
         A obj1 = new A(4,5);
        B obj = new B();
        // System.out.println(obj.a);

        // int A = obj.geta();
        // System.out.println(A);
        // obj.show();

        // int r1=obj.add(10, 20);
        // int r2=obj.add(10, 20, 30);
        // System.out.println(r1 + " " + r2);
        //obj1.a;
        //System.out.println(A.a);//static variable
       // A.show1(obj1);
    }
}
