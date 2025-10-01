class calculator{
    int a; //property of the class
    public int add(int n1,int n2){  //behavior of the class
        int r= n1+n2;
        return r;
    }
    public String getMeApen(int cost){
        if (cost >=10){
            return "pen";
        }
        return "nothing";
    }
}

public class Firstclass {

    public static void main(String[] args) {
        int num1=45;
        int num2=45;
        calculator ref = new calculator();

        int result=ref.add(num1,num2);
        String result2=ref.getMeApen(15);
        System.out.println("result " + result + " with "+ result2);
    }
}