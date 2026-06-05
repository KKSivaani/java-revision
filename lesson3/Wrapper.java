package lesson3;

public class Wrapper {
  public static void main(String[] args) {
    int num1 = 10;
    Integer num2 = Integer.valueOf(num1); // Boxing
    Integer num3 = num1; // Auto-boxing

    System.out.println("num1: " + num1);
    System.out.println("num2: " + num2);
    System.out.println("num3: " + num3);

    int num4 = num2.intValue(); // Unboxing
    int num5 = num3; // Auto-unboxing

    System.out.println("num4: " + num4);
    System.out.println("num5: " + num5);

    String str = "12";
    int num6 = Integer.parseInt(str); // Converting String to int
    System.out.println("num6*2: " + num6*2);
  }
  
}
