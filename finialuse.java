
// final class Calc{

//     public void show(){
//         System.out.println("In calc show");
//     }
//      public final void add(int a, int b){
//         System.out.println(a+b);
//     }
// }
//  class Calc{

//      public void show(){
//         System.out.println("In calc show");
//     }
//     final public void add(int a, int b){
//         System.out.println(a+b);
//     }
// }

// class Advcalc extends Calc{ // can not inherit final class
  
//     }


// class VeryAdvcalc extends Calc{ // can not override final method
//     public void add(int a, int b){
//         System.out.println(a-b);
//     }
// }




public class finialuse {
    public static void main(String[] args) {
        // final  keyword
       // final int num = 8;

    //    Calc obj = new Calc();
    //     obj.show();
    //      obj.add(10, 20);
    // }

    int num =7;
    Integer num1 = num; // autoboxing

    int num2 = num1; // auto-unboxing
    System.out.println(num2);
    }
}
