package src;

import java.util.Scanner;

public class ScannerClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter your name : ");

        // String name = sc.nextLine();

        // System.out.println("Hello, " + name + "!");

        while (sc.hasNextInt()) {
            System.out.println(sc.nextInt());
        }

        sc.close();
    }
}
