package lesson4;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class BufferedReaderExample {
  
  public static void main(String[] args) throws IOException {
    try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) // Using try-with-resources to ensure the BufferedReader is closed automatically
    {
      System.out.print("Enter your name (BufferedReader): ");
      String name = reader.readLine();
      System.out.println("Hello, " + name + "!");
      
      System.out.print("Enter your age (BufferedReader): ");
      int age = Integer.parseInt(reader.readLine());
      System.out.println("You are " + age + " years old.");
      
    } catch (IOException e) {
      System.out.println("An error occurred while reading input: " + e.getMessage());
    }
  }
}
