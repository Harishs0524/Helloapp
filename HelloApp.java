/**
 * HelloApp.java – UC3 Version
 * Displays a personalized greeting.
 * If no name is provided, defaults to "World".
 *
 * @author Developer Name
 * @version 3.0
 * @since UC3
 */

public class HelloApp {

    public static void main(String[] args) {

        // Default name
        String name = "World";

        // Check if user provided a name
        if (args.length > 0) {
            name = args[0];
        }

        // Print greeting
        System.out.println("Hello, " + name + "!");
    }
}
