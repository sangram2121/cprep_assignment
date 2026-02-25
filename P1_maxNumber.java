import java.util.*;
public class P1_maxNumber {
    public static void main(String[] args) {

        // Check if at least one number is provided
        if (args.length == 0) {
            System.out.println("Please provide numbers as command line arguments.");
            return;
        }

        // Convert first argument to integer and assume it as maximum
        int max = Integer.parseInt(args[0]);

        // Loop through remaining arguments
        for (int i = 1; i < args.length; i++) {
            int num = Integer.parseInt(args[i]);

            if (num > max) {
                max = num;
            }
        }

        // Print maximum number
        System.out.println("Maximum number is: " + max);
    }
}