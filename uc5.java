public class uc5{

    public static void main(String[] args) {

        String greeting;

        // Check if no arguments are provided
        if (args.length == 0) {
            greeting = "Hello, World!";
        } else {
            StringBuilder namesBuilder = new StringBuilder();

            // Enhanced for loop to iterate through arguments
            for (String name : args) {
                if (namesBuilder.length() > 0) {
                    namesBuilder.append(", ");
                }
                namesBuilder.append(name);
            }

            greeting = "Hello, " + namesBuilder.toString() + "!";
        }

        // Print the greeting
        System.out.println(greeting);
    }
}