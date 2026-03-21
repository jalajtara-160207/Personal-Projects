package com.gla.projects;
import java.util.Scanner;
public class Projects {
    public static void main(String[] args) {

        int num1, num2;
        int op= Integer.parseInt("'+','-','*','/'");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the numbers:");
        num1 = sc.nextInt();
        num2 = sc.nextInt();

        System.out.println("Enter the operator (+, -, *, /):");

        int result;
        System.out.println("\n**************Welcome to My Project !!**************");
        System.out.println("1.Addition:");
        System.out.println("2.Substraction:");
        System.out.println("3.Multiplication:");
        System.out.println("4.Division:");

        switch (op) {
            case '+':
                result = num1 + num2;
                break;

            case '-':
                result = num1 - num2;
                break;

            case '*':
                result = num1 * num2;
                break;

            case '/':
                if (num2 == 0) {
                    System.out.println("Division by zero is not allowed.");
                    return;
                }
                result = num1 / num2;
                break;

            default:
                System.out.println("Invalid operator.");
                return;
        }
        System.out.println("The final result:");
        System.out.println(num1 + " " + op + " " + num2 + " = " + result);
    }
}