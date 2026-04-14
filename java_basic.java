// This is the boilerplate code for a basic Java program that prints "Hello, World!" to the console.

import java.util.Scanner;

public class java_basic {

    public static void calculatSum(int num1, int num2){
        int sum = num1+ num2;
        System.out.println("The sum is:"+ sum);
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int number1 = sc.nextInt();
       int number2 = sc.nextInt();
       calculatSum(number1, number2);
    }
}



