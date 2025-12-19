package com.calculator.calculator_cl;

import java.util.Scanner;

public class Calculator1 {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome ::: CLI Calculator");

        while (true) {

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            System.out.print("Enter operator (+, -, *, /): ");
            char operator = sc.next().charAt(0);

            try {
                double result = 0;

                switch (operator) {
                    case '+':
                       Addition add = new Addition(num1, num2);
                        result = add.calculate();
                        break;

                    case '-':
                        Subtraction sub = new Subtraction(num1, num2);
                        result = sub.calculate();
                        break;

                    case '*':
                        Multiplication mul = new Multiplication(num1, num2);
                        result = mul.calculate();
                        break;

                    case '/':
                        Division div = new Division(num1, num2);
                        result = div.calculate();
                        break;

                    default:
                        System.out.println("Invalid operator");
                        continue;
                }

                System.out.println("Result: " + result);

            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }

            System.out.print("Do you want to continue? (yes/no): ");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                break;
            }
        }

        System.out.println("Thank you!");
        sc.close();
    }

}
