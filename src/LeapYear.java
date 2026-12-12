import java.util.Scanner;

public class LeapYear {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Welcome to new year Calculator\n");
        System.out.print("Please enter the year that you want to check = ");
        int year = input.nextInt();

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Yes your year is Leap year");

        } else {
            System.out.println("No your year is Leap year");{

            }
        }


    }      }