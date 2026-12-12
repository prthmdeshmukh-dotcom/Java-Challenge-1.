import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Welcome to the Age Calculator ");
        System.out.print("Please enter your age: ");
        int age = input.nextInt();


        if  (age >= 65 ) {
            System.out.println("You are a Senior citizen");
        } else if (age >= 20) {
            System.out.println("You are am adult");
        }  else if (age >= 13) {
            System.out.println("You are a Teenager");
        } else {
            System.out.println("You are a child");

        }
    }
}
