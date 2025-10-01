public class strings {
    public static void main(String[] args) {
        String name="deepak"; //1st way of creating an string and assigning some variable to it
        String name1=new String("Deepak"); //Another way of creating an object of string and then assigning some value to it

        System.out.println(name.charAt(2));

        //String Buffer
        StringBuffer sb = new StringBuffer("deepak");
         sb.append(" kar"); //adding new value into existing string

        System.out.println(sb.capacity()); //22
        System.out.println(sb);

        //TO convert bufferstring into string we use anothe method which is .tostring()
        String name2 = sb.toString();
        System.out.println(name2);
        //we Can also delete a string element/character using stringbuffer using deleteCharAt method by passing index value onto it
        //sb.deleteCharAt(2);
        //System.out.println(sb); //2nd e is missing here

        //we CAN add some character or string also by specifying index position into it
        sb.insert(6, "kumar ");
        System.out.println(sb); 
    }
}
