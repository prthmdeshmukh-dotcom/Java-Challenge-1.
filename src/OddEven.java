import java.util.Scanner;

public class OddEven {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Welcome to odd even calculator\n");
        System.out.print("Please enter your number:");
        int num = input.nextInt();

        if (num % 2 == 0) {
            System.out.println("Your number is even");
        } else {
            System.out.println("Your number is odd nymber");

        }
    }
}
