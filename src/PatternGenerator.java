/*
Problem Statement:
Write a program to print below pattern -> i and j and k => 5
5 5 5 5 5
5 4 4 4 4
5 4 3 3 3
5 4 3 2 2
5 4 3 2 1
*/

import java.util.Scanner;

public class PatternGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int term = sc.nextInt();
        for (int i = term; i > 0; i--) {
            for (int j = term; j > i; j--) {
                System.out.print(j + " ");
            }
            for (int k = 0; k < i; k++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
        System.out.println("\n");
    }
}
