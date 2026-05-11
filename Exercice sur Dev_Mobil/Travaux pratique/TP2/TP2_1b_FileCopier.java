import java.util.Scanner;
import java.io.*;

public class TP2_1b_FileCopier {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter input file name: ");
        String inFile = scanner.nextLine();
        
        System.out.print("Enter output file name: ");
        String outFile = scanner.nextLine();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(inFile));
             PrintStream ps = new PrintStream(new FileOutputStream(outFile))) {
            
            String line;
            while ((line = reader.readLine()) != null) {
                ps.println(line);
            }
            
            System.out.println("File copied successfully from " + inFile + " to " + outFile);
            
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found - " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        
        scanner.close();
    }
}