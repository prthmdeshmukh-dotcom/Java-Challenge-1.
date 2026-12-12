import java.util.Scanner;

public class BitwiseCompliment {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Welcome to Showcase of not/Compliment Operator: ");
        System.out.print("Please Enter First Number: ");
        int num = input.nextInt();

        int result = ~num;
        System.out.print("Result is: " + result);
    }
}
