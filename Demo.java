
class A{
    public void show(){
        System.out.println("In A show");
    }
    public void config(){
        System.out.println("In A config");
    }
}
class B extends A{
    public void show(){
        System.out.println("In show B");
    }

}

//This and super explained here

// class A{
//     public A(){
//         super();
//         System.out.println("In A");
//     }
//     public A(int i){
//         super();
//         System.out.println("In A int");
//     }

// }
// class B extends A{
//     public B(){
//         super();
//         System.out.println("In B");
//     }
//     public B(int i){
//         this();
//         System.out.println("In B int");
//     }
// }


public class Demo {
    public static void main(String[] args) {
      //  B obj = new B(54);

      B obj = new B();
      obj.show();
      obj.config();
    }
}
