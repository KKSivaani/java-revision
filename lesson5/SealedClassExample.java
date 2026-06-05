package lesson5;

sealed class A permits B, C, D {
  void methodA() {
    System.out.println("Method A in sealed class A");
  }
}
final class B extends A {
  void methodB() {
    System.out.println("Method B in final class B");
  }
}
non-sealed class C extends A {
  void methodC() {
    System.out.println("Method C in non-sealed class C");
  }
}
sealed class D extends A permits E {
  void methodD() {
    System.out.println("Method D in class D extending sealed class A");
  }
}

final class E extends D {
}

public class SealedClassExample {
  public static void main(String[] args) {
    A a = new B(); // Allowed, B is a permitted subclass of A
    a.methodA();
    // a.methodB(); // Not allowed, methodB is not in class A

    C c = new C(); // Allowed, C is a permitted subclass of A
    c.methodA();
    c.methodC();

    D d = new D(); // Allowed, D is a permitted subclass of A
    d.methodA();
    d.methodD();

    E e = new E(); // Allowed, E is a permitted subclass of D
    e.methodA();
    e.methodD();
    
  }
  
}
