 
class Calc{
   public int add(int a, int b){
      return a+b;
   }
    public int sub(int a, int b){
        return a-b;
    }

}

public class Calculator {
   public static void main(String[] args) {
   // Advcalc obj = new Advcalc();    // single inheritance
    VeryAdvcalc obj = new VeryAdvcalc();    // multilevel inheritance 
    System.out.println(obj.add(10, 20));
    System.out.println(obj.sub(100, 20));
    System.out.println(obj.multiply(10, 20));
    System.out.println(obj.power(2, 3));
    
   }
}
    

