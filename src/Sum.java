import java.util.Scanner;

public class Sum {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to our Calculator");
        System.out.println("Please Enter First Number: ");
        int firstNum = input.nextInt();
        System.out.print("Now, please enter the second number: ");
        int SecondNum = input.nextInt();
        int sum = firstNum + SecondNum;
        System.out.println("Sum of your numbers is: " + sum );
    }
}
