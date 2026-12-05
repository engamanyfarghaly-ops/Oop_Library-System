package org.example;

import java.util.Scanner;

public class JavaAssist {            //class name
    public static void main(String[] args) {    //the main method with array of string on non-primitive type.

        //the line show the numbers from10 to 1 descending using for loop.
       System.out.println("Print Numbers Descending");
        for (int i = 10; i > 0; i--) {
            System.out.println(i);             //this line to print result in separated line
        }
        //the line show the numbers from 1 to 10 and
        // if the number is odd or even using for loop with modulus.
        System.out.println("Odd Or Even");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {                    /*if condition is a decision-making statement used
             to execute a block of code only when a specified condition is true.*/
               System.out.println(i + ": Even");
            } else {
                System.out.println(i + ": Odd");
            }
        }
        //this method to show if the number entered is
        // "positive or negative or equal zero using if condition.
        System.out.println("check the number is positive or negative");
        int num = 3;
        if (num > 0) {
            System.out.println("positive");
        } else if (num == 0) {
            System.out.println("zero");
        } else {
            System.out.println("negative");
        }
        System.out.println(" calculate sum of two numbers");
        int num1 = 10;                    //initialization of integer variable num1.
        int num2 = 20;                   //int is primitive data type.
        int sum;                        // declaration of integer value.
        sum = num1 + num2;             //assignation of variable.
        System.out.println("sum=" + sum);

        Scanner scanner = new Scanner(System.in);
        /* non premitive or complex data type used to rap and
        allow  to enter the required value*/
        int choice;
        do {                                       //do-while control condition.
            System.out.println("=========================");
            System.out.println("Number Analyzer Menu");
            System.out.println("=========================");
            System.out.println("1 - Print Numbers 10 to 1");
            System.out.println("2 - Print Even/Odd Report");
            System.out.println("3 - Check Number Type");
            System.out.println("4 - Calculate Sum Between Two Numbers");
            System.out.println("5 - Exit");
            System.out.println("Enter your choice: ");
            choice = scanner.nextInt();           //method for scanner is int.
            switch (choice) {                     //control condition check on variable with specific values.
                case 1:
                    System.out.println("Print Numbers Descending");
                    break;                          //to print only the previous line not all the cases.
                case 2:
                    System.out.println("print Odd Or Even");
                    break;
                case 3:
                    System.out.println("Check Number Type");
                    int number=scanner.nextInt();
                    if (number>0) {
                        System.out.println("the number is positive");
                    } else if (number==0) {
                        System.out.println("the number is zero");
                    }else{
                        System.out.println("the number is negative");
                    } break;
                case 4:
                    System.out.println("print sum of two numbers");
                    System.out.println("enter the first Number");
                    int number1=scanner.nextInt();
                    System.out.println("enter the second Number");
                    int number2=scanner.nextInt();
                    int result=number1+number2;
                    System.out.println("sum=" +result);
                    break;
                case 5:
                    System.out.println("thank you for using number analyzer");
                    break;
                default:                            //if switch condition not true execute this line.
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        } while (choice != 5);
        /*while is used for iterations for many times when condition of while is true
        and if condition is false it will not execute but
        by using do while it while do and execute one iteration before check while condition
        In awhile, the condition is checked first
        In do-while, the condition is checked after executing the loop body */
        scanner.close();           // to close scanner
        
    }
}










