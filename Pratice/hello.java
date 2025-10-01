public class hello {

    public static void main(String[] args) {
        int num; // declaration
        num = 3; // intialiaztion
        int num1 = 129;
        byte num2 = 5;
        short sh = 455;
        long l = 5478l;

        float f = 78.5f;
        double d = 8.25;

        char c = 'k';

        boolean b = true;

        System.out.println("num1=" + num1 + ", num2=" + num2 + ", sh=" + sh + ", l=" + l + ", f=" + f + ", d=" + d
                + ", c=" + c + ", b=" + b);

        // typeCasting
        byte b1 = 127;
        int a1 = 12;
        // a1=b1;//implicit typecasting
        b1 = (byte) a1; // Explicit typecasting
        System.out.println(b1);
        // Type Promotion
        byte a = 10;
        byte b3 = 30;
        int result = a * b3; // type promotion from byte to int
        System.out.println(result);

        // Arithemetical Operator
        int num4 = 7;
        num4 += 5;
        System.out.println(num4);
        num4++; // post increment //fetch the value and then increment
        ++num4;// pre increment //increment the value then fetch it
        System.out.println(num4);

        // relational Operator
        int s = 8;
        int j = 4;
        boolean result1 = s > j;
        System.out.println(result1);
        // Logical Operator we use this opearator when we want to check multiple
        // operator in one expression

        int x = 10;
        int y = 45;
        int xa = 56;
        int xb = 78;
        boolean r = x > y && xa < xb; // this expression are called short circuit expression as if 1st one is true
                                      // then it not looking into another expression it looking into another location
                                      // only if 1st epression is false
        boolean q = x > y || xa < xb;
        boolean w = x < y != xa < xb;

        System.out.println(w);
    }
}