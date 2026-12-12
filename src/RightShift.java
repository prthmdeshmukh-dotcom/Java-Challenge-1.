import java.util.Scanner;

public class RightShift {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to showcase Rightshift Operator\n");
        System.out.print("Please enter your number ");
        int num = input.nextInt();

        int result = num >> 1;
        System.out.print("Your Result is: " + result);

    }

}
