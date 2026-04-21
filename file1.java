import java.io.*;
import java.util.Scanner;

public class file1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            FileWriter fw = new FileWriter("source.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            System.out.println("Enter content to write in source file:");
            String content = sc.nextLine();

            bw.write(content);
            bw.close();

            System.out.println("Source file created successfully!");


            FileInputStream fin = new FileInputStream("source.txt");
            FileOutputStream fout = new FileOutputStream("destination.txt");

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = fin.read(buffer)) != -1) {
                fout.write(buffer, 0, bytesRead);
            }

            fin.close();
            fout.close();

            System.out.println("File copied successfully!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
