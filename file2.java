import java.io.*;
import java.util.Scanner;

public class file2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            FileWriter fw1 = new FileWriter("f1.txt");
            System.out.println("Enter content for f1.txt:");
            String content = sc.nextLine();

            fw1.write(content);
            fw1.close();

            System.out.println("f1.txt created successfully!");


            FileReader f1 = new FileReader("f1.txt");
            FileWriter f2 = new FileWriter("f2.txt");

            int i;

            while ((i = f1.read()) != -1) {
                f2.write(i);
            }

            f1.close();
            f2.close();

            System.out.println("File copied from f1.txt to f2.txt successfully!");

        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }

        sc.close();
    }
}
