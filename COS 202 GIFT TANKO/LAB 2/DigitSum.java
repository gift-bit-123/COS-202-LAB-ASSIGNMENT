//GIFT TANKO
//CIS/CSC/25/110
//TASK 2.7

/**
 * A simple class to calculate the sum of the digits of a three-digit number.
 */

public class DigitSum {
    public static void main(String[] args) {
        int number = 293;

        int hundreds = number / 100;          
        int tens     = (number / 10) % 10;    
        int ones     = number % 10;           

        int sum = hundreds + tens + ones;

        System.out.println("Number: " + number);
        System.out.println("Digits: " + hundreds + " + " + tens + " + " + ones);
        System.out.println("Sum:    " + sum);
    }
}