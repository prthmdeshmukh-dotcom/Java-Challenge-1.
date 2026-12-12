import java.util.Scanner;

public class FahrenheitToCelcius  {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Temperature converter");
        System.out.print("Enter your temp in F :");
        Float fah = input.nextFloat();
        float cal = (fah - 32) * 5/9;
        System.out.println("Your temperature is: " + cal + "c");
    }
}
