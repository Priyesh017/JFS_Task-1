/*
Problem Statement:
Write a java program to find the smallest number among three numbers
*/

import java.util.Scanner;

public class MinimumFinder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers: ");
        int firstNumber = sc.nextInt();
        int secondNumber = sc.nextInt();
        int thirdNumber = sc.nextInt();
        if(firstNumber > secondNumber) {
            if(secondNumber > thirdNumber) {
                System.out.print("Third Number " + thirdNumber + " is the smallest");
            } else {
                System.out.print("Second Number " + secondNumber + " is the smallest");
            }
        } else {
            System.out.print("First Number " + firstNumber + " is the smallest");
        }
        System.out.println("\n");
    }
}
