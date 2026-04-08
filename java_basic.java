// This is the boilerplate code for a basic Java program that prints "Hello, World!" to the console.

import java.util.Scanner;

public class java_basic {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int number = sc.nextInt();

       if(number > 0){
        System.out.println("POSITIVE");
       }else{
        System.out.println("NEGATIVE");
       }
    }
}



