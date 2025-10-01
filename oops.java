class Calc{
    public int add(int a , int b){
        int c =  a + b;
        System.out.println("Addition:- "+ c);
        return c;
    }
    // method overloading
    public int add(int a , int b, int d){
        int c =  a + b + d;
        System.out.println("Addition:- "+ c);
        return c;
    }
}

class Student{
    String name;
    int age;
    int rollno;
}
public class oops {
    
    public static void main(String[] args) {
        // multi dimesional array
        // int nums [] [] = new int [5][5];

        // for (int i = 0; i < 5; i++) {
        //     for (int j = 0; j < 5; j++) {
        //         nums[i][j] = (int)(Math.random()*10);

        //     }
        //     System.out.println();
        // }

        // for (int i = 0; i < 5; i++) {
        //     for (int j = 0; j < 5; j++) {
        //         System.out.print(nums[i][j] + "");

        //     }
        //     System.out.println();
        // }
         

        //1 dimesional array
        // int nums[] = new int[20];
        // for (int i = 0; i < 10;i++){ 
        //     nums[i] = i;
        // }

        // for (int i = 0; i < 10;i++){ 
        //     System.out.println(nums[i]);
        // }


        //arrays of objects
        Student s1 = new Student();
        s1.name = "John";
        s1.age = 20;
        s1.rollno = 1;

        Student s2 = new Student();
        s2.name = "Doe";
        s2.age = 21;
        s2.rollno = 2;

        Student s3 = new Student();
        s3.name = "Smith";
        s3.age = 22;
        s3.rollno = 3;

        Student arr[] = new Student[3];
        arr[0] = s1;
        arr[1] = s2;
        arr[2] = s3;

        for (Student arr1 : arr) {
            System.out.println("Name:- " + arr1.name + " " + "Age:- " + arr1.age + " " + "Rollno:- " + arr1.rollno);
        }

        
       
}


}

    

//Objeect Oriented Programming
// 1. Class :- A class is a blueprint for the object.
// 2. Object :- Object is an instance of the class. or Properties and behavior of the object.
//jvm is creating object of the class.
//FOR COMPILATION JDK IS USED
//JVM IS USED FOR EXECUTION
//JRE IS USED FOR BOTH COMPILATION AND EXECUTION