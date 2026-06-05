package lesson2;


class A {
  A() {
    System.out.println("In A");
  }

  void show() {
    System.out.println("In show of A");
  }
}

public class AnonymousObj {
  public static void main(String[] args) {
    new A().show();
    new A();
  }
}
