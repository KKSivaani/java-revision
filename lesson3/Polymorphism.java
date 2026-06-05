package lesson3;

class A {
  public void show() {
    System.out.println("In A");
  }
}

class B extends A {
  public void show() {
    System.out.println("In B");
  }
}

class C extends A {
  public void show() {
    System.out.println("In C");
  }

}

public class Polymorphism {
  public static void main(String[] args) {
    A a = new A();
    a.show();
    B b = new B();
    b.show();
    C c = new C();
    c.show();

    A a1 = new B(); // Upcasting
    a1.show(); // This will call the show method of class B due to dynamic method dispatch

    A a2 = new C(); // Upcasting
    a2.show(); // This will call the show method of class C due to dynamic method dispatch
  }

}
