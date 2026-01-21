/*
Problem Statement:
Write down the program to reverse the given number using loops
*/

import java.util.Scanner;

public class NumberReverser {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to be reversed: ");
        int inputNumber = sc.nextInt();
        int storeReverseNumber = 0;
        int copyInputNumber = inputNumber;
        while(copyInputNumber > 0) {
            int remainder = copyInputNumber % 10;
            storeReverseNumber = storeReverseNumber * 10 + remainder;
            copyInputNumber = copyInputNumber / 10;
        }
        System.out.print("Reverse of " + inputNumber + " is: " + storeReverseNumber);
        System.out.println("\n");
    }
}
