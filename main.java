import java.util.*;
public class Main {
public static void main(String[] args) {
    int input = recursive.getInput();
    int output = recursive.getFactorial(input);
    System.out.println("The factorial of " + input + " is " + output);
}
class recursive {
    static int getInput() {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        boolean valid = false;
        
        //Reprompt until a valid integer input is received
        while (valid == false) {
            System.out.println("Enter an integer to calculate the factorial of: ");
            String input = scanner.nextLine();
            try {
                number = Integer.parseInt(input);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid integer.");
            }
        }
        return number;
    }
    static int getFactorial(int number) {
        if (number == 1) {
            return 1;
        } else {
            return (getFactorial(number - 1) * number);
        }
    }
}
}