public class conditional {

    public static void main(String[] args) {
        // int x=8;
        // if (x>10){
        //     System.out.println("hello");
        // }
        // else{
        //     System.out.println("bye");
        // }

        // if (x>10 && x<=20){
        //     System.out.println("you are inside this range");
        // } else{
        //     System.out.println("you are outside this range");
        // }

        int x=8;
        int y=10;
        int z=20;
        if (x>y && x>z){
            System.out.println(x);
        }
        else if(y>z){
            System.out.println(y);
        }
        else{
            System.out.println(z);
        }
        
    }
}