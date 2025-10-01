
// @FunctionalInterface
// interface A{
//     void show();
// }
@FunctionalInterface
interface B{
    void show(int i,int j);
}
public class lambdaexp {
    public static void main(String args []) {
        // A obj = () ->{ //lambda expression is used to implement the abstract method of interface A 
        //         System.out.println("In show");
        //     } ; 
        // obj.show(); 
        B obj = (i,j) ->{
            System.out.println("In show "+i+" "+j);
        };
        obj.show(5,6);
    };
        
    };

    
