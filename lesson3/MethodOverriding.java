package lesson3;

class A {
  void add(int n1,int n2){
    System.out.println("In A: " + (n1 + n2));
  }
}
class B extends A{
  void add(int a, int b){
    System.out.println("In B: " + (a + b));
  }
}

public class MethodOverriding {
  public static void main(String[] args) {
    A a = new A();
    a.add(2, 3);
    B b = new B();
    b.add(4, 5);
    A a2 = new B();
    a2.add(6, 7);
   // B b2 =  new A(); // This will cause a compile-time error because you cannot assign a superclass object to a subclass reference.
  }
}
