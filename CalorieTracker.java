import java.util.Scanner;

public class CalorieTracker {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your daily calorie intake: ");
            String input = scanner.nextLine();
            
            if (isNumeric(input)) {
                int calorieIntake = Integer.parseInt(input);
                if (calorieIntake < 1500) {
                    System.out.println("Calorie Intake: Below recommended range.");
                } else if (calorieIntake <= 5000) {
                    System.out.println("Calorie Intake: Within recommended range.");
                } else {
                    System.out.println("Calorie Intake: Above recommended range.");
                }
            } else {
                System.out.println("Error: Please enter a valid numeric value.");
            }
        }
    }

    public static boolean isNumeric(String str) {
        try {
            Integer.valueOf(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}