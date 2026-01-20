import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isContinue = true;
        while(isContinue) {
            System.out.println("Choose A: Write a program to print the numbers from 10 to 50 using loop/while loop");
            System.out.println("Choose B: Write a program that find a given number is negative or positive");
            System.out.println("Choose C: Write down the program to reverse the given number using loops");
            System.out.println("Choose D: Write a java program to find the smallest number among three numbers");
            System.out.println("Choose E: Write a java program that takes the purchase amount as input and calculates the final payable amount after applying the discount\n" +
                    "1. If the purchase amount is less than 500, no discount is applied\n" +
                    "2. if the purchase amount is between 500 and 1000, a 10% discount is applied\n" +
                    "3. If the purchase amount is greater than 1000, a 20% discount is applied");
            System.out.println("Choose F: Write a program to print below pattern -> i and j and k => 5\n" +
                    "5 5 5 5 5\n" +
                    "5 4 4 4 4\n" +
                    "5 4 3 3 3\n" +
                    "5 4 3 2 2\n" +
                    "5 4 3 2 1");
            System.out.println("Choose X: Exit the loop");
            System.out.print("Enter your choice: ");
            char choice = sc.next().charAt(0);
            switch(choice) {
                case 'A':
                    Print10to50.print10To50();
                    break;
                case 'B':
                    PositiveNegativeNumber.positiveNegativeNumber();
                    break;
                case 'C':
                    ReverseNumber.reverseNumber();
                    break;
                case 'D':
                    SmallestNumber.smallestNumber();
                    break;
                case 'E':
                    DiscountApplication.discountApplication();
                    break;
                case 'F':
                    Pattern.pattern();
                    break;
                case 'X':
                    isContinue = false;
                    System.out.println("Loop Exited");
                    break;
                default:
                    System.out.println("Enter a valid option\n");
            }
        }
        sc.close();
    }
}