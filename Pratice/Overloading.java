class InnerOverloading {
    public int add(int a ,int b){
        return a+b;
    }
    public int add(int a ,int b,int c){
        return a+b+c;   
    }
    
}

public class Overloading {
    public static void main(String[] args) {
        InnerOverloading obj = new InnerOverloading();
        int result = obj.add(10,12);
        int result2 = obj.add(45,78,77);

        System.out.println("result "+result + " result2 "+ result2);
    }
}
