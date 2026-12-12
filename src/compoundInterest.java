import java.util.Scanner;

public class compoundInterest{
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to compound Interest Calculator\n");
        System.out.print("Please enter your principle amount Rs");
        int principal = input.nextInt();
        System.out.print("Now,Tell me your rate of interest:");
        float rate = input.nextFloat();
        System.out.print("Now,Tell me for how many years are you borrowing this money");
        float years = input.nextFloat();

        double compInt =principal * Math.pow((1  + rate / 100), years );
        System.out.print("Your compound interest is Rs:" + compInt );






    }
}
