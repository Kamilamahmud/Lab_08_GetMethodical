import java.util.Scanner;

public class FavNumbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Prompt for favorite integer
        int favInt = SafeInput.getInt(in, "Enter your favorite integer");
        System.out.println("Your favorite integer is: " + favInt);

        // Prompt for favorite double
        double favDouble = SafeInput.getDouble(in, "Enter your favorite double");
        System.out.println("Your favorite double is: " + favDouble);
    }
}
