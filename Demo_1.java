 public class Demo_1 {
    
    public static void main(String[] args) {
        String str ="deepak kumar kar";

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if (ch =='a' || ch =='e' || ch=='i' ||ch=='o'||ch=='u'){
                System.out.print(ch);
            }
        }
    }
}
