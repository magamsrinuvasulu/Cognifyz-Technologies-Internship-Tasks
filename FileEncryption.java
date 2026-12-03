import java.io.*;
import java.util.Scanner;
public class FileEncryption {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Encryption");
        System.out.println("2. Decryption");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter file name or path: ");
        String fileName = sc.nextLine();
        String outputFile = (choice == 1) ? "encrypted.txt" : "decrypted.txt";
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile));
        int ch;
        while ((ch = br.read()) != -1) {
            if (choice == 1)
                ch = ch + 3;
            else if (choice == 2)
                ch = ch - 3;
            else {
                System.out.println("Invalid choice!");
                br.close();
                bw.close();
                sc.close();
                return;
            }
            bw.write(ch);
        }
        br.close();
        bw.close();
        System.out.println("File processed successfully!");
        System.out.println("Output saved as: " + outputFile);
        sc.close();
    }
}
