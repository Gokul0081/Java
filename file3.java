import java.io.*;
import java.util.Scanner;

public class file3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            FileWriter fw = new FileWriter("numbers.txt");

            System.out.println("Enter number of integers:");
            int n = sc.nextInt();

            System.out.println("Enter integers:");
            for (int i = 0; i < n; i++) {
                int num = sc.nextInt();
                fw.write(num + " ");   
            }

            fw.close();
            System.out.println("numbers.txt created successfully!");


            FileReader fr = new FileReader("numbers.txt");
            Scanner fileScanner = new Scanner(fr);


            FileWriter evenFile = new FileWriter("even.txt");
            FileWriter oddFile = new FileWriter("odd.txt");


            while (fileScanner.hasNextInt()) {
                int num = fileScanner.nextInt();

                if (num % 2 == 0) {
                    evenFile.write(num + " ");
                } else {
                    oddFile.write(num + " ");
                }
            }


            fr.close();
            fileScanner.close();
            evenFile.close();
            oddFile.close();

            System.out.println("Even and Odd files created successfully!");

        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }

        sc.close();
    }
}
