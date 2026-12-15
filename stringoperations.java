
import java.util.Scanner;

public class stringoperations {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Accept email address
        System.out.print("Enter student email address: ");
        String email = sc.nextLine();

        // 1. Find length
        System.out.println("\n1. Length of email: " + email.length());

        // 2. Extract username
        int at = email.indexOf('@');

        if (at != -1) {
            String username = email.substring(0, at);
            System.out.println("2. Username: " + username);

            // 3. Extract domain and compare
            String domain = email.substring(at + 1);
            System.out.println("3. Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("Belongs to BMSCE institution.");
            } else {
                System.out.println("Does not belong to BMSCE institution.");
            }
        } else {
            System.out.println("Invalid email: @ symbol is missing.");
        }

        // 4. Convert to lowercase
        String lowerEmail = email.toLowerCase();
        System.out.println("\n4. Lowercase email: " + lowerEmail);

        // 5. Check prefix
        System.out.print("\n5. Enter registration number prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix)) {
            System.out.println("Email starts with the given prefix.");
        } else {
            System.out.println("Email does not start with the given prefix.");
        }

        // 6. Check suffix
        if (email.toLowerCase().endsWith("bmsce.ac.in")) {
            System.out.println("\n6. Email ends with valid domain.");
        } else {
            System.out.println("\n6. Email does not end with valid domain.");
        }

        // 7. Replace domain
        String updatedEmail = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in"
        );
        System.out.println("\n7. Updated email: " + updatedEmail);

        // 8. Check specific sequence
        System.out.print("\n8. Enter character or sequence to search: ");
        String search = sc.nextLine();

        if (email.contains(search)) {
            System.out.println("Email contains the given sequence.");
        } else {
            System.out.println("Email does not contain the given sequence.");
        }

        // 9. Remove leading and trailing spaces
        String trimmedEmail = email.trim();
        System.out.println("\n9. Trimmed email: " + trimmedEmail);

        // 10. Compare two email addresses
        System.out.print("\n10. Enter another email address: ");
        String email2 = sc.nextLine();

        if (email.trim().equalsIgnoreCase(email2.trim())) {
            System.out.println("Both email addresses are identical.");
        } else {
            System.out.println("Both email addresses are different.");
        }

        sc.close();
    }
}
