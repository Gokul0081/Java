import java.util.Scanner;

public class stringmani {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = sc.nextLine();
        System.out.println("Length: " + input.length());
        System.out.println("Uppercase: " + input.toUpperCase());
        System.out.println("Lowercase: " + input.toLowerCase());
        String extra = "= Hi";
        System.out.println("Concatenated: " +input.concat(extra));
        if (input.length() >= 3) {
            System.out.println("Substring (0 to 3): " + input.substring(0, 3));
        }
        String reversed = new StringBuilder(input).reverse().toString();
        System.out.println("Reversed: " + reversed);
        if (input.equals(reversed)) {
            System.out.println("It is a palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
        sc.close();
    }
}

