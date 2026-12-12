import java.util.Scanner;

public class OddEvenBitwise {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Welcome to odd/Even calculator ");
        System.out.print("Please enter a number between = ");
        int num = input.nextInt();

        if ((num & 1) == 0) {
            System.out.print("Your number is odd ");
        } else {
            System.out.print("Your number is even ");

        }

    }
}
