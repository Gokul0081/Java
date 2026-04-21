import java.util.Scanner;


class InvalidCredentialsException extends Exception {
    public InvalidCredentialsException(String message) {
        super(message);
    }
}

public class userauth {


    static void authenticate(String username, String password) 
            throws InvalidCredentialsException {
        

        String validUsername = "admin";
        String validPassword = "1234";

        if (!username.equals(validUsername)) {
            throw new InvalidCredentialsException("Invalid Username!");
        }

        if (!password.equals(validPassword)) {
            throw new InvalidCredentialsException("Invalid Password!");
        }

        System.out.println("Authentication Successful!");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Username: ");
            String user = sc.nextLine();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            authenticate(user, pass);

        } catch (InvalidCredentialsException e) {
            System.out.println("Authentication Failed: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
