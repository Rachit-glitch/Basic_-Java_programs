// Name: Rachit Sanjel

import java.util.Scanner;

public class BinaryChanger {

    // Method to convert a 4-bit binary string to decimal using conditionals
    public static int binaryToDecimal(String binary) {
        int decimal = 0;

        // Check each bit manually
        if (binary.charAt(0) == '1') {
            decimal = decimal+ 8; 
        }
        if (binary.charAt(1) == '1') {
            decimal = decimal+ 4; 
        }
        if (binary.charAt(2) == '1') {
            decimal =decimal+ 2; 
        }
        if (binary.charAt(3) == '1') {
            decimal =decimal+ 1; 
        }

        return decimal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Enter first binary number
        System.out.println("Enter a 4-bit binary number:");
        String binary1 = input.nextLine();

        // Enter second binary number
        System.out.println("Enter another 4-bit binary number:");
        String binary2 = input.nextLine();

        // Convert binary strings to decimal
        int decimal1 = binaryToDecimal(binary1);
        int decimal2 = binaryToDecimal(binary2);

        // Print the decimal values
        System.out.println("The first number is " + decimal1);
        System.out.println("The second number is " + decimal2);

        // Add the numbers and print the result
        int sum = decimal1 + decimal2;
        System.out.println("Added together is " + sum);
    }
}
