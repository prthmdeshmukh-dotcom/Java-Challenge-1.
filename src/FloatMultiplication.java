import java.util.Scanner;

public class FloatMultiplication {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("We are doing float multiplication\n");
        System.out.println("Please enter your first decimal number: ");
        double first = input.nextDouble();
        System.out.print("Now, please enter second number: ");
        double second = input.nextDouble();

        Double mul = first * second;
        System.out.println("\n Result is : "+ mul);

        }
}
