import java.util.Scanner;

public class EmailOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String entered = sc.nextLine();
        String email = entered.trim();   // clean copy used for all operations

        System.out.print("Enter prefix to check (like USN): ");
        String prefix = sc.nextLine();

        System.out.print("Enter text to search (like cse or 2025): ");
        String search = sc.nextLine();

        System.out.print("Enter second email to compare: ");
        String email2 = sc.nextLine();

        String validDomain = "bmsce.ac.in";
        int at = email.indexOf('@');

        if (at == -1) {
            System.out.println("Invalid email: @ symbol is missing.");
            return;
        }

        System.out.println("\n----- Email Operations -----");

        // 1. Length
        System.out.println("1. Length of email: " + email.length());

        // 2. Username
        String username = email.substring(0, at);
        System.out.println("2. Username: " + username);

        // 3. Domain and compare
        String domain = email.substring(at + 1);
        System.out.println("3. Domain: " + domain);
        if (domain.equals(validDomain)) {
            System.out.println("   Email belongs to the institution.");
        } else {
            System.out.println("   Email does not belong to the institution.");
        }

        // 4. Lowercase
        System.out.println("4. Lowercase: " + email.toLowerCase());

        // 5. Starts with prefix
        if (email.startsWith(prefix)) {
            System.out.println("5. Email starts with " + prefix);
        } else {
            System.out.println("5. Email does not start with " + prefix);
        }

        // 6. Ends with valid domain
        if (email.endsWith(validDomain)) {
            System.out.println("6. Email ends with " + validDomain);
        } else {
            System.out.println("6. Email does not end with " + validDomain);
        }

        // 7. Replace domain
        String updated = email.replace(validDomain, "cse.bmsce.ac.in");
        System.out.println("7. Updated email: " + updated);

        // 8. Contains
        if (email.contains(search)) {
            System.out.println("8. Email contains \"" + search + "\"");
        } else {
            System.out.println("8. Email does not contain \"" + search + "\"");
        }

        // 9. Trim
        System.out.println("9. Before trim: [" + entered + "]");
        System.out.println("   After trim : [" + entered.trim() + "]");

        // 10. Compare ignoring case
        if (email.equalsIgnoreCase(email2.trim())) {
            System.out.println("10. Both emails are identical (ignoring case).");
        } else {
            System.out.println("10. Emails are not identical.");
        }

        sc.close();
    }
}
