package dayofweek;

import java.util.Scanner;

public class DayOfWeek {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

        while (true) {
            System.out.print("Enter a number from 1 to 7: ");
            int userInput = scanner.nextInt();

            if (userInput >= 1 && userInput <= 7) {
                System.out.println("The day associated with " + userInput + " is " + days[userInput - 1]);
                break;
            } else {
                System.out.println("Invalid input. Please enter a number from 1 to 7.");
            }
        }

        
    }
}
