import java.util.Scanner;

public class Grading {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Grade calculator\n");
        System.out.print("Please enter your percentage = ");
        Float percenatge = input.nextFloat();
        if (percenatge >=90) {
            System.out.println("you have got A ");
        } else if (percenatge >= 75) {
            System.out.println("you have got B ");
        }  else if (percenatge >= 60) {
            System.out.println("you have got C,Work Hard Next Time");
        }  else if (percenatge >= 30) {
            System.out.println("you have got D, You seriously need to work harder");
        } else {
             System.out.println("Sorry You have failed the test Got a f ");
        }

    }
}
