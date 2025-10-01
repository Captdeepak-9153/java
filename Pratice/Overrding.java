class Calc{
    public int add(int a, int b){
        return a+b;
    }
}

class AdvCalc extends Calc{
    // public int add(int a ,int b){
    //     return a+b+1;
    // }
}




public class Overrding {
    public static void main(String[] args) {
        AdvCalc obj = new AdvCalc();
        int r1 =obj.add(4, 5);
        System.out.println(r1);
    }
}
