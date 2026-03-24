public class UC4 {
    public static void main(String[] args) {

        // If no arguments, print default greeting
        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            // Join all names with comma and space
            String names = String.join(", ", args);

            // Print formatted greeting
            System.out.println("Hello, " + names + "!");
        }
    }
}