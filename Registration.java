import java.util.Scanner;

public class Registration {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // USERNAME
        System.out.print("Enter username: ");
        String username = input.nextLine();

        boolean usernameValid = false;

        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username successfully captured.");
            usernameValid = true;
        } else {
            System.out.println("Username invalid.");
        }

        // PASSWORD
        System.out.print("Enter password: ");
        String password = input.nextLine();

        boolean hasUpper = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        boolean passwordValid = false;

        if (password.length() >= 8) {

            for (int i = 0; i < password.length(); i++) {
                char c = password.charAt(i);

                if (Character.isUpperCase(c)) {
                    hasUpper = true;
                } else if (Character.isDigit(c)) {
                    hasNumber = true;
                } else if (!Character.isLetterOrDigit(c)) {
                    hasSpecial = true;
                }
            }

            if (hasUpper && hasNumber && hasSpecial) {
                System.out.println("Password successfully captured.");
                passwordValid = true;
            } else {
                System.out.println("Password Invalid.");
            }
        } else {
            System.out.println("Password Invalid.");
        }

        //  LOGIN RESULT
        if (usernameValid && passwordValid) {
            System.out.println("Login successful.");
        } else {
            System.out.println("Login failed.");
        }

        input.close();
    }
}