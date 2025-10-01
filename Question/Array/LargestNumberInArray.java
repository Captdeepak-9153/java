package Question.Array;

import java.util.*;

//Write a program to find the largest and smallest element in an array.
public class LargestNumberInArray {
    // public static void main(String[] args) {
    // double maxelement = -1e9;

    // int[] numbers = {45,78,44,66,85,14,25};

    // for(int i=0; i<numbers.length;i++){
    // if (maxelement <= numbers[i]){
    // maxelement=numbers[i];
    // }
    // }
    // System.out.println(maxelement);
    // }
    // // smallest in array
    // public static void main(String[] args) {
    // int[] numbers = {45,78,44,66,85,14,25};
    // int min =numbers[0];

    // for (int i=1;i<numbers.length;i++){
    // if (min>numbers[i]){
    // min=numbers[i];
    // }
    // }
    // System.out.println(min);
    // }

    // Reverse in array
    // public static void main(String[] args) {
    // int[] numbers = {45,78,44,66,85,14,25};
    // int [] duplicate=new int[numbers.length];
    // for(int i = numbers.length-1; i>=0;i--){
    // duplicate[numbers.length-i-1] = numbers[i];
    // }

    // for(int i=0; i<duplicate.length;i++){
    // System.out.println(duplicate[i]);
    // }
    // }
    // public static void main(String[] args) {
    // int[] numbers = {45,78,44,66,85,14,25};
    // for (int i=numbers.length-1;i>=0;i--){
    // System.out.println(numbers[i]);
    // }
    // }

    // public static void main(String[] args) {
    // int[] numbers = { 45, 78, 44, 66, 85, 14, 25 };
    // for (int i = 0, j = numbers.length-1; i < j; i++, j--) {
    // int temp = numbers[i];
    // numbers[i] = numbers[j];
    // numbers[j] = temp;
    // }

    // for (int i=0; i<numbers.length;i++){
    // System.out.println(numbers[i]);
    // }
    // }

    // Write a program to find the sum and average of all elements in an array.
    // public static void main(String[] args) {
    // int[] numbers = { 45, 78, 44, 66, 85, 14, 25 };

    // int sum=0;
    // for (int i=0;i<numbers.length;i++){
    // sum+=numbers[i];
    // }

    // System.out.println("sum is" +sum);
    // System.out.println("Avg is " + sum/numbers.length);
    // }

    // Write a program to search for an element in an array (Linear Search).

    // public static void main(String[] args) {
    // int[] numbers = { 45, 78, 44, 66, 85, 14, 25 };

    // Scanner scanner = new Scanner(System.in);
    // int target = scanner.nextInt();

    // for (int i=0; i<numbers.length;i++){
    // if (target == numbers[i]){
    // System.out.println("Number found");
    // break;
    // }
    // }
    // }

    // Write a program to find duplicate elements in an array.

    // public static void main(String[] args) {
    // int[] numbers = { 45, 78, 44, 45, 85, 14, 25 };

    // Scanner sc = new Scanner(System.in);

    // int target = sc.nextInt();

    // for (int i=0; i<numbers.length;i++){
    // if (numbers[i] == target){
    // System.out.println("Duplicate Found!");
    // break;
    // }
    // }
    // }

    // Write a program to find the second largest element in an array.

    // public static void main(String[] args) {
    // int[] numbers = { 45, 78, 44, 45, 85, 14, 25 };
    // int max = Integer.MIN_VALUE;
    // int secondmax=Integer.MIN_VALUE;
    // for(int i =0;i<numbers.length;i++){
    // if (numbers[i] > max){
    // secondmax = max;
    // max=numbers[i];
    // }
    // if (numbers[i] < max && numbers[i] > secondmax){
    // secondmax=numbers[i];
    // }
    // }
    // System.out.println(secondmax);
    // }

    // Write a program to check number is palindrome or not?

    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // int number = sc.nextInt();
    // int dummy=number;
    // int sum=0;
    // while (dummy>0) {
    // int rem=dummy%10;
    // sum=sum*10+rem;
    // dummy= dummy/10;
    // }
    // if (number == sum){
    // System.out.println("it is a palindrome");
    // }
    // else{
    // System.out.println("It is not a palindrome");
    // }
    // }


    //Write a program to check it is armstrong or not
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int number = sc.nextInt();
    //     // String str= number + "";
    //     // int length=str.length();
    //     int length = String.valueOf(number).length();
    //     int sum=0;
    //     int dummy=number;
    //     while (dummy>0) {
    //         int rem=dummy%10;
    //         sum += Math.pow(rem, length);
    //         dummy=dummy/10;
    //     }
    //     if (number==sum){
    //         System.out.println("it is armstrong");
    //     }else{
    //         System.out.println("it is not a armstrong number");
    //     }
    //     sc.close();
    // }

    //Write a program to check it is prime or not
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int count=0;
        for(int i=1;i<number;i++){
            if(number%i==0){
                count++;
            }
        }
        if (count==2){
            System.out.println("It is a Prime Number.");
        }else{
            System.out.println();
        }
    }
}
