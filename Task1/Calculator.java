package Task1;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the First Number: ");
        double first = input.nextDouble();
        System.out.println("Enter an Operator(+,-,*,/)");
        char operator =input.next().charAt(0);
        System.out.println("Enter the Second Number: ");
        double second = input.nextDouble();

        switch (operator) {
            case '+':
                System.out.println(first + second);
                break;
            case '-':
                System.out.println(first - second);
                break;
            case '*':
                System.out.println(first * second);
                break;
            case '/':
                if (second != 0){
                    System.out.println(first / second);
        } else {
                    System.out.println("Cannot divide by '0' ");
                }
                break;
        }

    }
}
