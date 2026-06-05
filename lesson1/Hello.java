package lesson1;
class Hello {
  public static void main(String a[]) {
    // primitives
    int n1 = 5;
    byte n2 = 10;
    short n3 = 15;
    long n4 = 780000000L;
    float n5 = 7.8f;
    double n6 = 7.8;
    char grade = 'A';
    boolean isPassed = true;

    int num1 = 0b101;
    System.out.println(num1);

    double num2 = 1.23e3;
    System.out.println(num2);

    int num3 = 10_00_00_000;
    System.out.println(num3);

    double num4 = 10_00_00_000;
    System.out.println(num4);

    char c = 'a';
    c++;
    System.out.println(c);

    int a1 = 257;
    byte k = (byte) a1;
    System.out.println(k);

    a1 += 10;
    System.out.println(a1);
  }
}
