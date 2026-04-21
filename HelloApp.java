/**
 * UC5: Display "Hello" with Multiple Command-Line Arguments
 * If names are provided, greet each name using enhanced for loop.
 * If no names are provided, display default message.
 */

public class HelloApp {

    public static void main(String[] args) {

        // Check if arguments are provided
        if (args.length > 0) {

            // Enhanced for loop to iterate through all names
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }

        } else {
            // Default message
            System.out.println("Hello, World!");
        }
    }
}
