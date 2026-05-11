/* 2. Compiler le fichier Java
javac TP2_1a_EchoApp.java

# 3. Exécuter le programme
java TP2_1a_EchoApp**/

import java.util.Scanner;

public class TP2_1a_EchoApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;
        
        System.out.println("Enter text (type 'stop' to exit):");
        
        while (true) {
            input = scanner.nextLine();
            if (input.equals("stop")) {
                break;
            }
            System.out.println(input);
        }
        
        scanner.close();
        System.out.println("Application terminated.");
    }
}