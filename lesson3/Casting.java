package lesson3;

class A {
  void show() {
    System.out.println("In A");
  }
}

class B extends A {
  void show() {
    System.out.println("In B");
  }
  void display() {
    System.out.println("In B display");
  }
}

public class Casting {
  public static void main(String[] args) {
    int num = 10;
    double d = num; // Implicit casting (widening)
    System.out.println("Value of d: " + d);

    double d2 = 9.99;
    int num2 = (int) d2; // Explicit casting (narrowing)
    System.out.println("Value of num2: " + num2);

    // Upcasting
    A a = new B(); // This is allowed because B is a subclass of A  
    a.show(); // This will call the show method of class B due to dynamic method dispatch
    //a.display(); // This will cause a compile-time error because the display method is not defined in class A

    // Downcasting
    B b = (B) a; // This is allowed because a is actually an instance of B
    b.show(); // This will call the show method of class B
    b.display(); // This will call the display method of class B
  }
  
}
