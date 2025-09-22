package ie.atu.week2;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        //prompt the user for a second number
        //display total to screen
        Scanner scan1 = new Scanner(System.in);
        //please first number
        System.out.println("Please enter a number;");
        double firstNum = scan1.nextDouble();
        System.out.println("you enetered " + firstNum);

        //Please enter second number
        System.out.println("Please enter a second number: ");
        double secondNum = scan1.nextDouble();
        System.out.println("You entered " + secondNum);

        //Please enter an action
        System.out.println("Please enter an operation (add, subtract, divide, multiply");
        String operation = scan1.next();

        double result = switch (operation) {
            case "add" -> {
                yield firstNum - secondNum;
            }
            case "subtract" -> {
                firstNum - secondNum;
            }
            case "multiply" -> {
                firstNum * secondNum;
            }
            case "divide" -> {
                firstNum / secondNum;
            }
        };
        //Output
        System.out.println("equals " + operation);

    }
}
