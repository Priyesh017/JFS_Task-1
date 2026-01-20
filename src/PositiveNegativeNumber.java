/*
Write a program that find a given number is negative or positive
*/

import java.util.Scanner;

public class PositiveNegativeNumber {
    public static void positiveNegativeNumber() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int inputNumber = sc.nextInt();
        if(inputNumber == 0) {
            System.out.print("Neutral Number");
        } else if (inputNumber > 0) {
            System.out.print("Positive Number");
        } else {
            System.out.print("Negative Number");
        }
        System.out.println("\n");
    }
}
