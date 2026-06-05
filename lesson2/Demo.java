package lesson2;

class Calculator {
  public int add(int n1, int n2) {
    return n1 + n2;
  }
  public double add(double n1, int n2) {
    return n1 + n2;
  }
  public int add(int n1, int n2, int n3) {
    return n1 + n2 + n3;
  }
}

public class Demo {
  public static void main(String[] args) {
    Calculator calc = new Calculator();
    int r1 = calc.add(3, 4);
    System.out.println(r1);
    int r2 = calc.add(3, 4, 5);
    System.out.println(r2);
    double r3 = calc.add(3.45, 4);
    System.out.println(r3);
  }

}
