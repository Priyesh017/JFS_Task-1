import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isContinue = true;
        while(isContinue) {
            System.out.println("Choose A: Loop Range Printer");
            System.out.println("Choose B: Sign Checker");
            System.out.println("Choose C: Number Reverser");
            System.out.println("Choose D: Minimum Finder");
            System.out.println("Choose E: Discount Calculator");
            System.out.println("Pattern Generator");
            System.out.println("Choose X: Exit the loop");
            System.out.print("Enter your choice: ");
            char choice = sc.next().charAt(0);
            switch(choice) {
                case 'A':
                    LoopRangePrinter.main(args);
                    break;
                case 'B':
                    SignChecker.main(args);
                    break;
                case 'C':
                    NumberReverser.main(args);
                    break;
                case 'D':
                    MinimumFinder.main(args);
                    break;
                case 'E':
                    DiscountCalculator.main(args);
                    break;
                case 'F':
                    PatternGenerator.main(args);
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