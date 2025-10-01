public class Demo {
    public static void main(String[] args) {
        VeryAd obj = new VeryAd();

        int r1= obj.add(30, 10);
        int r2 = obj.sub(40, 10);
        int r3= obj.mul(30, 10);
        int r4 = obj.div(40, 10);


        System.out.println(r1 + " " + r2);
        System.out.println(r3 + " " + r4);
    }
}
