import java.awt.*;
import java.util.Scanner;

public class BitwiseAnd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Showcasing Bitwise And operator\n");
        System.out.print("Please enter the first number:");
        int first = input.nextInt();
        System.out.print("Now,Please enter the other number:");
        int second =  input.nextInt();

        int result = first & second;
        System.out.print("Result is: " +  result);


    }
}
