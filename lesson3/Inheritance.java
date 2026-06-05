package lesson3;

public class Inheritance {
  public static void main(String[] args) {
    AdvCalc c = new AdvCalc();
    int r1 = c.add(4, 5);
    int r2 = c.sub(4, 5);
    int r3 = c.mul(4, 5);
    int r4 = c.div(4, 5);
    System.out.println("Addition: " + r1);
    System.out.println("Subtraction: " + r2);
    System.out.println("Multiplication: " + r3);
    System.out.println("Division: " + r4);
  }
  
}
