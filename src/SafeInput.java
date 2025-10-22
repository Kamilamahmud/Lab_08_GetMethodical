import java.util.Scanner;

public class SafeInput {

    // Method A
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";
        do {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    // Method B
    public static int getInt(Scanner pipe, String prompt) {
        int retVal = 0;
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                pipe.nextLine(); // clear buffer
                done = true;
            } else {
                System.out.println("You must enter an integer!");
                pipe.nextLine(); // discard bad input
            }
        } while (!done);

        return retVal;
    }

    // Method C
    public static double getDouble(Scanner pipe, String prompt) {
        double retVal = 0;
        boolean done = false;

        do {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble()) {
                retVal = pipe.nextDouble();
                pipe.nextLine(); // clear buffer
                done = true;
            } else {
                System.out.println("You must enter a double!");
                pipe.nextLine(); // discard bad input
            }
        } while (!done);

        return retVal;
    }

    // 👉 Add your other methods here (getRangedInt, getRangedDouble, getYNConfirm, getRegExString)

}