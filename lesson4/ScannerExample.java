package lesson4;

import java.util.Scanner;

public class ScannerExample {
  
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    
    System.out.print("Enter your name (Scanner): ");
    String name = scanner.nextLine();
    System.out.println("Hello, " + name + "!");
    
    System.out.print("Enter your age (Scanner): ");
    int age = scanner.nextInt();
    System.out.println("You are " + age + " years old.");
    
    scanner.close();
  }
}
