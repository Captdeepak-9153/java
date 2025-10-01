//custom exception
class DeepakException extends Exception{
    public DeepakException(String s){
        super(s);
    } 
}

public class expeception {
    public static void main(String[] args) {
        int i =20;
        int j=0;

        // int arr[] = new int[4];
        try {
            j =18/i;

            if(j==0)
                throw new DeepakException("Divide by zero");
        } catch (DeepakException e) {
            System.out.println("something went wrong" + e);
        }
        // catch(ArrayIndexOutOfBoundsException e){
        //     System.out.println("array index out of bound");
        // }

        System.out.println(j);

        System.out.println("bye");}
}
