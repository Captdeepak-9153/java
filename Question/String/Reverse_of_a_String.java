package Question.String;

import java.util.*;

public class Reverse_of_a_String {
    // //Write a Program to print the character of strings
    // public static void main(String[] args) {
    // String name="deepak";
    // for(int i=0;i<name.length();i++){
    // System.out.println(name.charAt(i));
    // }
    // }
    // Write a program to reverse a string.
    // public static void main(String[] args) {
    // String name="deepak";
    // for (int i=name.length()-1;i>=0;i--){
    // System.out.println(name.charAt(i));
    // }
    // }

    // Wap Java Program to count the Characters in the given string.
    // public static void main(String[] args) {
    // String s="JspiderS@#123";
    // int uc=0;
    // int lc=0;
    // int nc=0;
    // int sc=0;

    // for (int i=0;i<s.length();i++){
    // char c=s.charAt(i);
    // if (c >='A' && c<='Z') uc++;
    // else if (c >='a' && c<='z') lc++;
    // else if(c>='0' && c<='9') nc++;
    // else sc++;
    // }
    // System.out.println("uc= "+uc);
    // System.out.println("lc= "+lc);
    // System.out.println("nc= "+nc);
    // System.out.println("sc= "+sc);
    // }

    // //Write a Program To count the vowel Character in the given String
    // public static void main(String[] args) {
    // String s = "deepak";
    // int count=0;
    // for (int i=0;i<=s.length();i++){
    // char ch = s.charAt(i);
    // if (ch =='a' || ch=='e' || ch=='i'|| ch=='o' ||ch=='u'){
    // count++;
    // }
    // }
    // System.out.println(count);
    // }

    // Wap to Print sum of the no given in alpha numeric string
    // public static void main(String[] args) {
    // int sum=0;
    // String s ="Ram@123";
    // for (int i =0;i<s.length();i++){
    // char c=s.charAt(i);
    // if(c>='0' && c<='9'){
    // sum +=c-'0';
    // }
    // }
    // System.out.println(sum);
    // }

    // Wap to check string is Palindrome or not

    // Write a program to check string is palindrome or not?
    // public static void main(String[] args) {
    // Scanner sc =new Scanner(System.in);
    // String st = sc.nextLine();
    // //now iterate over the string
    // int i=0;
    // int j=st.length()-1;

    // while(i<j){
    // if (st.charAt(i) != st.charAt(j)) {
    // System.out.println("not a palindrome");
    // return;
    // }
    // i++;
    // j--;
    // }
    // System.out.println("it is a palindrome string");
    // }

    // Write a Program To count the vowel Character in the given String
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // String s = sc.nextLine();
    // int vcount = 0;
    // int consonant = 0;
    // for (int i = 0; i <= s.length() - 1; i++) {
    // char ch = s.charAt(i);
    // if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
    // vcount++;
    // } else {
    // consonant++;
    // }
    // }
    // System.out.println("Vowels: " + vcount + " " + " Consonats: " + consonant);
    // }

    // Count the number of words in a string
    // public static void main(String[] args) {
    // Scanner sc= new Scanner(System.in);
    // String st = sc.nextLine();
    // int count=0;
    // for(int i=0; i<st.length();i++){
    // char ch= st.charAt(i);
    // if ((ch >='a' && ch <='z')|| (ch>='A' && ch<='z')){
    // count++;
    // }
    // }
    // System.out.println(count);
    // }

    // Find the frequency of characters in a string.
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // String s = sc.nextLine(); // Example input: Deepakkk

    // // Loop over each character
    // for (int i = 0; i < s.length(); i++) {
    // int frequencyCount = 0;
    // boolean alreadyCounted = false;

    // // Check if this character is already counted before
    // for (int k = 0; k < i; k++) {
    // if (s.charAt(i) == s.charAt(k)) {
    // alreadyCounted = true;
    // break;
    // }
    // }

    // if (alreadyCounted) {
    // continue; // skip printing duplicates
    // }

    // // Count frequency
    // for (int j = 0; j < s.length(); j++) {
    // if (s.charAt(i) == s.charAt(j)) {
    // frequencyCount++;
    // }
    // }

    // System.out.println(s.charAt(i) + " has the frequency of: " + frequencyCount);
    // }
    // }

    // Write a program to check if two strings are anagrams.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        if (s1.length() != s2.length()) {
            System.out.println("it is  not a anagram");
            System.exit(0);
        }

        char c1[] = s1.toCharArray();
        char c2[] = s2.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        for (int i = 0; i < c1.length; i++) {
            if (c1[i] != c2[i]) {
                System.out.println("it is  not a anagram");
                System.exit(0);
            }
        }

        System.out.println("it is anagram");

    }
}
