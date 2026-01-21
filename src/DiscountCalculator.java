/*
Problem Statement:
Write a java program that takes the purchase amount as input and
calculates the final payable amount after applying the discount
1. If the purchase amount is less than 500, no discount is applied
2. if the purchase amount is between 500 and 1000, a 10% discount is applied
3. If the purchase amount is greater than 1000, a 20% discount is applied
*/

import java.util.Scanner;

public class DiscountCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the purchase amount: ");
        double purchaseAmount = sc.nextDouble();
        if(purchaseAmount >= 500) {
            if(purchaseAmount <= 1000) {
                double discount = purchaseAmount * 0.1;
                double discountedAmount = purchaseAmount - discount;
                System.out.print("Discounted amount after applying 10% discount is : " + discountedAmount);
            } else {
                double discount = purchaseAmount * 0.2;
                double discountedAmount = purchaseAmount - discount;
                System.out.print("Discounted amount after applying 10% discount is : " + discountedAmount);
            }
        } else {
            System.out.print("No discount applied");
        }
        System.out.println("\n");
    }
}
